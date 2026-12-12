# Customer Service

Microservice handling customer registration, profile management, and passenger data persistence for the ride-hailing platform.

## Tech Stack
- **Language:** Java
- **Framework:** Spring Boot, Spring Web, Spring Data JPA
- **Build Tool:** Maven

## Key Features
- Customer account registration and profile lookup (`CustomerController`)
- DTO-based request/response mapping (`CustomerRegisterDto`, `ResponseStructure`)
- Custom exception handling (`CustomerNotFoundException`, `GlobalExceptionHandler`)

## Running Locally
```bash
./mvnw spring-boot:run
