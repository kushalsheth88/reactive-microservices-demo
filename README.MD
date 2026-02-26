# Reactive Microservices Demo – Order Service + Product Service

Two Spring Boot WebFlux microservices communicating reactively with Resilience4j circuit breaker.

## Services
- **product-service**   → port 8081 – provides product information
- **order-service**     → port 8080 – calls product-service, serves simple UI, protected by circuit breaker

## Run locally
1. Start product-service
   cd product-service
   mvn spring-boot:run

2. Start order-service (in another terminal)
   cd order-service
   mvn spring-boot:run

3. Open http://localhost:8080/index.html
   Click "Get Order Details"

## Test circuit breaker
- Stop product-service
- Click button several times → after ~5 failures → fallback message

## Deployment notes
Update WebClient baseUrl in OrderServiceApplication.java with the real deployed URL of product-service before pushing to production.