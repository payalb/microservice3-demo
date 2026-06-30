FROM maven:3.9.11-amazoncorretto-21 AS builder
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

FROM amazoncorretto:21-alpine-jdk
WORKDIR /app
COPY --from=builder /app/target/CartService.jar cart-service.jar
EXPOSE 8083
ENTRYPOINT ["java", "-jar", "cart-service.jar"]