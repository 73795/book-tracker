
FROM eclipse-temurin:21-jdk AS build

WORKDIR /app

COPY . .

RUN chmod +x gradlew && ./gradlew clean shadowJar --no-daemon

FROM eclipse-temurin:21-jre

WORKDIR /app

COPY --from=build /app/build/libs/*-all.jar app.jar

EXPOSE 8080

ENTRYPOINT ["sh", "-c", "java -Dmicronaut.server.port=${PORT:-8080} -Dmicronaut.server.host=0.0.0.0 -jar app.jar"]
