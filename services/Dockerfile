# Stage 1: Build
FROM maven:3.9.16-eclipse-temurin-21-alpine AS builder
ARG SERVICE_NAME
WORKDIR /build

# 1. Cache dependencies first
COPY pom.xml .
COPY ${SERVICE_NAME}/pom.xml ${SERVICE_NAME}/
RUN mvn dependency:go-offline -pl ${SERVICE_NAME} -am -B

# 2. Now copy source and build
COPY ${SERVICE_NAME}/src ${SERVICE_NAME}/src
RUN mvn clean package -DskipTests -pl ${SERVICE_NAME} -am -B

# 3. Extract Spring Boot layers for faster startup
WORKDIR /extract
RUN java -Djarmode=layertools -jar /build/${SERVICE_NAME}/target/${SERVICE_NAME}-*.jar extract

# Stage 2: Runtime t
FROM eclipse-temurin:21-jre-jammy
ARG SERVICE_NAME
WORKDIR /app


RUN groupadd -r appuser && useradd -r -g appuser appuser
USER appuser

# Copy layers in order: dependencies, then snapshot, then app
COPY --from=builder /extract/dependencies/ ./
COPY --from=builder /extract/spring-boot-loader/ ./
COPY --from=builder /extract/snapshot-dependencies/ ./
COPY --from=builder /extract/application/ ./

EXPOSE 8080
HEALTHCHECK --interval=30s --timeout=3s CMD wget -qO- http://localhost:8081/actuator/health | grep UP || exit 1

# Senior: memory aware, graceful shutdown
ENTRYPOINT ["java", "-XX:MaxRAMPercentage=75.0", "-XX:+UseG1GC", "org.springframework.boot.loader.launch.JarLauncher"]