# Image d'execution legere (JRE seulement, base Alpine)
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
# Le jar est construit avant par Maven (mvn package) dans Jenkins
COPY target/backend-1.0.0.jar app.jar
EXPOSE 8089
ENTRYPOINT ["java", "-jar", "app.jar"]
