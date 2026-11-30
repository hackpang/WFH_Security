import html
import os
import re
import sys
from pathlib import Path
from xml.etree import ElementTree


def local_name(element):
    return element.tag.rsplit("}", 1)[-1]


def markdown_cell(value):
    return html.escape(" ".join(str(value).split())).replace("|", "&#124;")


def append_summary(lines):
    summary_path = os.environ.get("GITHUB_STEP_SUMMARY")
    if not summary_path:
        raise RuntimeError("GITHUB_STEP_SUMMARY is not set")
    with open(summary_path, "a", encoding="utf-8") as summary:
        summary.write("\n".join(lines) + "\n")


def source_path(raw_path):
    path = Path(raw_path)
    if path.is_absolute():
        try:
            return path.relative_to(Path.cwd()).as_posix()
        except ValueError:
            return path.name
    return path.as_posix()


def quality_summary():
    lines = ["## PMD 静态扫描", ""]
    report = Path("target/pmd.xml")
    if not report.exists():
        lines.append("未生成 PMD 报告（可能在编译或扫描完成前失败）。")
        append_summary(lines)
        return

    root = ElementTree.parse(report).getroot()
    findings = []
    for file_element in root.iter():
        if local_name(file_element) != "file":
            continue
        filename = source_path(file_element.attrib.get("name", ""))
        for violation in file_element:
            if local_name(violation) == "violation":
                findings.append((filename, violation))

    if not findings:
        lines.append("未发现 PMD 违规项。")
    else:
        lines.extend([
            "发现 **{}** 项违规：".format(len(findings)),
            "",
            "| 文件 | 行号 | 规则 | 优先级 | 说明 |",
            "|---|---:|---|---:|---|",
        ])
        for filename, violation in findings:
            lines.append("| {} | {} | {} | {} | {} |".format(
                markdown_cell(filename),
                markdown_cell(violation.attrib.get("beginline", "")),
                markdown_cell(violation.attrib.get("rule", "")),
                markdown_cell(violation.attrib.get("priority", "")),
                markdown_cell(violation.text or ""),
            ))
    append_summary(lines)


def test_summary():
    lines = ["## 单测、覆盖率与变异测试", ""]
    report_dir = Path("target/surefire-reports")
    test_cases = []
    for report in sorted(report_dir.glob("TEST-*.xml")):
        root = ElementTree.parse(report).getroot()
        for element in root.iter():
            if local_name(element) == "testcase":
                test_cases.append(element)

    if test_cases:
        passed = failed = errors = skipped = 0
        results = []
        for case in test_cases:
            child_results = {local_name(child): child for child in case}
            if "error" in child_results:
                status = "错误"
                errors += 1
                detail_element = child_results["error"]
            elif "failure" in child_results:
                status = "失败"
                failed += 1
                detail_element = child_results["failure"]
            elif "skipped" in child_results:
                status = "跳过"
                skipped += 1
                detail_element = child_results["skipped"]
            else:
                status = "通过"
                passed += 1
                detail_element = None

            detail = ""
            if detail_element is not None:
                detail = detail_element.attrib.get("message") or detail_element.text or ""
            results.append((
                case.attrib.get("classname", ""),
                case.attrib.get("name", ""),
                status,
                detail,
            ))

        lines.extend([
            "**单测结果：** {} 通过，{} 失败，{} 错误，{} 跳过".format(
                passed, failed, errors, skipped
            ),
            "",
            "| 测试类 | 测试方法 | 结果 | 详情 |",
            "|---|---|---|---|",
        ])
        for classname, method, status, detail in results:
            lines.append("| {} | {} | {} | {} |".format(
                markdown_cell(classname),
                markdown_cell(method),
                status,
                markdown_cell(detail),
            ))
    else:
        lines.append("未找到 Surefire 测试报告（测试可能被跳过或在编译阶段失败）。")

    coverage_report = Path("target/site/jacoco/jacoco.xml")
    if coverage_report.exists():
        root = ElementTree.parse(coverage_report).getroot()
        lines.extend(["", "### JaCoCo 行覆盖率", ""])
        lines.extend([
            "| 类 | 方法 | 已覆盖行 | 总行数 | 覆盖率 |",
            "|---|---|---:|---:|---:|",
        ])
        found_classes = False
        for class_element in root.iter():
            if local_name(class_element) != "class":
                continue
            class_name = class_element.attrib.get("name", "").replace("/", ".")
            class_counter = next((
                child for child in class_element
                if local_name(child) == "counter" and child.attrib.get("type") == "LINE"
            ), None)
            if class_counter is not None:
                found_classes = True
                covered = int(class_counter.attrib.get("covered", "0"))
                total = covered + int(class_counter.attrib.get("missed", "0"))
                percentage = 100.0 * covered / total if total else 100.0
                lines.append("| **{}** | **类汇总** | {} | {} | {:.1f}% |".format(
                    markdown_cell(class_name), covered, total, percentage
                ))
            for method in class_element:
                if local_name(method) != "method":
                    continue
                counter = next((
                    child for child in method
                    if local_name(child) == "counter" and child.attrib.get("type") == "LINE"
                ), None)
                if counter is None:
                    continue
                found_classes = True
                covered = int(counter.attrib.get("covered", "0"))
                total = covered + int(counter.attrib.get("missed", "0"))
                percentage = 100.0 * covered / total if total else 100.0
                lines.append("| {} | {} | {} | {} | {:.1f}% |".format(
                    markdown_cell(class_name),
                    markdown_cell(method.attrib.get("name", "")),
                    covered,
                    total,
                    percentage,
                ))
        if found_classes:
            lines.append("")
            lines.append("门槛：`HealthController` 行覆盖率至少 80%。")
    else:
        lines.extend(["", "JaCoCo 报告未生成。"])

    mutation_report = Path("target/pit-reports/mutations.xml")
    if mutation_report.exists():
        root = ElementTree.parse(mutation_report).getroot()
        mutations = [element for element in root.iter() if local_name(element) == "mutation"]
        viable = [mutation for mutation in mutations if mutation.attrib.get("status") != "NON_VIABLE"]
        killed = sum(mutation.attrib.get("status") == "KILLED" for mutation in viable)
        score = 100.0 * killed / len(viable) if viable else 0.0
        lines.extend([
            "",
            "### PIT 变异测试",
            "",
            "杀死变异数：**{}/{}**，变异覆盖率：**{:.1f}%**（门槛 80%）。".format(
                killed, len(viable), score
            ),
            "",
            "| 生产方法 | 检测到变异的单测方法 | 变异结果 |",
            "|---|---|---|",
        ])
        for mutation in mutations:
            values = {
                local_name(child): child.text or ""
                for child in mutation
            }
            test_match = re.search(r"\[method:([^\]]+)\]", values.get("killingTest", ""))
            test_method = test_match.group(1) if test_match else "未被单测检测到"
            lines.append("| {}.{} | {} | {} |".format(
                markdown_cell(values.get("mutatedClass", "")),
                markdown_cell(values.get("mutatedMethod", "")),
                markdown_cell(test_method),
                markdown_cell(mutation.attrib.get("status", "")),
            ))
    else:
        lines.extend(["", "PIT 变异测试报告未生成。"])

    append_summary(lines)


if len(sys.argv) != 2 or sys.argv[1] not in ("quality", "tests"):
    raise SystemExit("Usage: ci-summary.py quality|tests")

if sys.argv[1] == "quality":
    quality_summary()
else:
    test_summary()
