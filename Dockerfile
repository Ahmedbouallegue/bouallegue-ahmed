FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY target/*.jar app.jar
CMD ["java", "-cp", "app.jar", "tn.esprit.App"]
