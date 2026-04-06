FROM eclipse-temurin:17-jdk
WORKDIR /app
COPY target/auth-service.jar app.jar
EXPOSE 8090
CMD ["java", "-jar", "app.jar"]