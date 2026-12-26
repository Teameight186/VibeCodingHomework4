FROM eclipse-temurin:21-jdk AS build
WORKDIR /src
COPY Calculator.java .
RUN javac --release 21 -encoding UTF-8 -d classes Calculator.java \
    && jar --create --file calculator.jar --main-class Calculator -C classes .

FROM eclipse-temurin:21-jre AS runtime
WORKDIR /app
COPY --from=build /src/calculator.jar .
USER 10001:10001
ENTRYPOINT ["java", "-jar", "calculator.jar"]
