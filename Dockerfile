FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
RUN mvn -B -q dependency:go-offline
COPY src ./src
RUN mvn -B package

FROM eclipse-temurin:21-jre
COPY --from=build /app/target/name-sorter.jar /app/name-sorter.jar
# Names are read from and written to the mounted working directory.
WORKDIR /data
ENTRYPOINT ["java", "-jar", "/app/name-sorter.jar"]
