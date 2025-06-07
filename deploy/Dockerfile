FROM gradle:8.5-jdk21 AS build

WORKDIR /workspace/app

COPY . .

RUN gradle clean :go-with-tomato:assemble --stacktrace --parallel --console=plain

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /workspace/app/go-with-tomato/build/libs/*.jar app.jar

EXPOSE 8000

ENTRYPOINT ["java", "-jar", "app.jar"]