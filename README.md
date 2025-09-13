# Quiz App Microservices Architecture

This project is a Quiz Application built using a microservices architecture with Spring Boot and Spring Cloud. The system is composed of several independent services that communicate via service discovery and an API gateway.

## Architecture

```
Client → API Gateway (8765) → Service Discovery (8761) → Microservices
```

## Services

| Service             | Port   | Description                       |
|---------------------|--------|-----------------------------------|
| **Service Registry**| 8761   | Eureka Server                     |
| **API Gateway**     | 8765   | Spring Cloud Gateway              |
| **Quiz Service**    | 8082   | Manages quizzes                   |
| **Question Service**| 8081   | Handles questions                 |

> **Note:** Service ports can be configured via environment variables or `.env` files.

## Repository Structure

```
.
├── api-gateway/         # API Gateway (Spring Cloud Gateway)
├── question-service/    # Question microservice
├── quiz-service/        # Quiz microservice
├── srevise-registry/    # Eureka Service Registry
├── README.md
└── .vscode/
```

## Technologies Used

- Java 24
- Spring Boot 3.5.5
- Spring Cloud (Eureka, Gateway, OpenFeign)
- PostgreSQL (as database)
- Maven (with wrapper)
- Lombok
- spring-dotenv (for environment variable support)

## Configuration

Each service uses `.env` and `application.properties` files for configuration. Example `.env` files are provided in each service's `src/main/resources` directory.

## Running the Application

1. **Start the Service Registry (Eureka):**
   ```sh
   cd srevise-registry
   ./mvnw spring-boot:run
   ```

2. **Start the API Gateway:**
   ```sh
   cd api-gateway
   ./mvnw spring-boot:run
   ```

3. **Start the Microservices:**
   ```sh
   cd quiz-service
   ./mvnw spring-boot:run
   # In a new terminal:
   cd question-service
   ./mvnw spring-boot:run
   ```

4. **Access the Services:**
   - Eureka Dashboard: [http://localhost:8761](http://localhost:8761)
   - API Gateway: [http://localhost:8765](http://localhost:8765)

## Development

- Use the provided Maven wrapper (`mvnw`/`mvnw.cmd`) for builds.
- Environment variables can be set in `.env` files or via your shell.
- VS Code settings are included for Java development.

## License

Licensed under the Apache License, Version 2.0.