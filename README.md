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
