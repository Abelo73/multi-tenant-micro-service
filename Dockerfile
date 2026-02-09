# Build stage
FROM maven:3.9-eclipse-temurin-21-alpine AS build
WORKDIR /app
COPY pom.xml .
COPY shared-libs shared-libs
COPY microservices microservices
# Build the specific service passed via build-arg
ARG SERVICE_NAME
RUN mvn clean package -pl shared-libs/shared-common,shared-libs/shared-security,shared-libs/shared-multitenancy,microservices/${SERVICE_NAME} -am -DskipTests

# Run stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
ARG SERVICE_NAME
COPY --from=build /app/microservices/${SERVICE_NAME}/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]
