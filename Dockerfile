FROM eclipse-temurin:25-jre
WORKDIR /app
COPY target/employee-service-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
