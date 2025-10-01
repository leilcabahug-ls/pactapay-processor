# ===== Build stage =====
FROM eclipse-temurin:25-jdk-alpine AS build
RUN apk add --no-cache maven curl bash

WORKDIR /app
COPY pom.xml .
RUN mvn -B -Djava.net.preferIPv4Stack=true dependency:go-offline
COPY src ./src
RUN mvn -B -Djava.net.preferIPv4Stack=true clean package -DskipTests

# ===== Runtime stage =====
FROM eclipse-temurin:25-jdk-alpine AS run
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-Djava.net.preferIPv4Stack=true", "-jar", "app.jar"]
