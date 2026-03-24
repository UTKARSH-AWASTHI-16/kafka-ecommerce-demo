# Kafka E-commerce Demo

## Steps to Run
1. Start Kafka & Zookeeper (Docker):
   docker-compose up -d

2. Run Spring Boot:
   ./mvnw spring-boot:run

3. Hit API:
   POST http://localhost:8080/order
