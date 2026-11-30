# WFH_Security

居家办公安全项目。当前仓库包含可本地启动的 Spring Boot 后端基础框架。

## 技术栈

- JDK 8
- Maven
- Spring Boot 2.7.18（兼容 Java 8 的 Spring Boot 2.x 最终开源版本）

> Spring Boot 2.7.x 已结束社区维护。当前为满足 JDK 8 要求而选用；如后续可以升级 JDK，建议迁移至仍受支持的 Spring Boot 主版本。

## 本地运行

确认 `java -version` 使用 JDK 8，并且 `mvn -version` 可正常执行。在项目根目录运行：

```bash
mvn spring-boot:run
```

启动成功后访问 `http://localhost:8080/api/health`，预期返回：

```json
{"status":"UP"}
```

运行测试：

```bash
mvn test
```

打包并运行：

```bash
mvn clean package
java -jar target/wfh-security-0.0.1-SNAPSHOT.jar
```

## GitHub Actions

推送到 `feature/wfh_security` 或向该分支创建 Pull Request 时，CI 会运行 Java 静态检查、单元测试/覆盖率/变异测试，并在检查通过后构建 Spring Boot 可执行 JAR。静态检查通过 PMD 禁止生产代码和测试代码中的 `System.out.println`；JaCoCo 要求 `HealthController` 行覆盖率至少为 80%，PIT 要求变异测试通过率至少为 80%。每次运行的 Summary 会列出 PMD 命中项、单测方法和结果、各类覆盖率及 PIT 结果；完整 HTML/XML 报告可从对应 job 的 Artifacts 下载。

在 Actions 页面手动运行 workflow 时，可以分别取消静态检查、测试或打包。推送时也可以在提交说明中添加 `[skip-quality]`、`[skip-tests]` 或 `[skip-package]` 跳过对应 job。打包产物以 `aliyun-deployment-jar` artifact 发布，可下载后部署到阿里云 Java 运行环境。
