# Passo 1: Construir a aplicação usando Maven e OpenJDK 25
FROM maven:3.9-eclipse-temurin-25 AS build
COPY . .
RUN mvn clean package -DskipTests

# Passo 2: Correr a aplicação com uma imagem leve do JDK 25
FROM eclipse-temurin:25-jre-alpine
COPY --from=build /target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","/app.jar"]