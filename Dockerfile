FROM eclipse-temurin:8-jre
WORKDIR /app
COPY target/wfh-security-0.0.2-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
