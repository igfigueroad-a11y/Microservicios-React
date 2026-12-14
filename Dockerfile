# Etapa 1: Compilación con Maven y Java 21
FROM maven:3.9.9-eclipse-temurin-21-alpine AS builder
ARG SERVICE_DIR
WORKDIR /app

COPY ${SERVICE_DIR}/pom.xml .
RUN mvn dependency:go-offline -B

COPY ${SERVICE_DIR}/src ./src
RUN mvn clean package -DskipTests -B

# Etapa 2: Ejecución ligera con JRE 21
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=builder /app/target/*-SNAPSHOT.jar app.jar

ENTRYPOINT ["java", "-jar", "app.jar"]