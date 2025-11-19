# Multi-stage Dockerfile for Spring Boot (Java 17)

# ===== Build stage =====
FROM maven:3.9.9-eclipse-temurin-17 AS build
WORKDIR /build

# Cache dependencies
COPY pom.xml ./
RUN mvn -B -e -q -DskipTests dependency:go-offline

# Copy sources and build
COPY src ./src
RUN mvn -B -DskipTests package

# ===== Runtime stage =====
FROM eclipse-temurin:17-jre
WORKDIR /app

# Copy fat jar
# If the artifact name changes, this COPY with wildcard will still work
COPY --from=build /build/target/*.jar /app/app.jar

# Expose the Spring Boot default port
EXPOSE 8080

# JVM options can be injected via JAVA_OPTS env var
ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app/app.jar"]
