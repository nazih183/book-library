FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app
COPY . .
RUN mvn package -DskipTests

FROM eclipse-temurin:21-jre AS run
WORKDIR /app
COPY --from=build /app/target/*.jar .
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "book-library-0.0.1-SNAPSHOT.jar"]
