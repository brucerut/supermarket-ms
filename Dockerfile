FROM eclipse-temurin:17-jdk AS build

WORKDIR /app

COPY src/ ./src/

RUN mkdir -p out && \
    javac -d out src/*.java && \
    jar cfm SupermarketSystem.jar src/META-INF/MANIFEST.MF -C out .

FROM eclipse-temurin:17-jre

WORKDIR /app

COPY --from=build /app/SupermarketSystem.jar .

CMD ["java", "-jar", "SupermarketSystem.jar"]
