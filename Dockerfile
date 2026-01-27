FROM eclipse-temurin:17-jdk

WORKDIR /app

COPY target/manager-backend-1.0.0.jar app.jar

EXPOSE 9090

ENTRYPOINT ["java", "-jar", "app.jar"]
