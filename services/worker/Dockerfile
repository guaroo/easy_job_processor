FROM maven:3.9-eclipse-temurin-21 AS build

WORKDIR /app

COPY pom.xml .

COPY services/common/pom.xml services/common/pom.xml
COPY services/api/pom.xml services/api/pom.xml
COPY services/worker/pom.xml services/worker/pom.xml
COPY services/common/src services/common/src
COPY services/worker/src services/worker/src

RUN mvn -pl services/common,services/worker -am clean package -DskipTests

FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/services/worker/target/*.jar app.jar
ENTRYPOINT ["java", "-jar", "app.jar"]