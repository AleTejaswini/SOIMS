FROM eclipse-temurin:24-jre

WORKDIR /app

COPY target/SOIMS.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]