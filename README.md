# WalkDog Clean

A dog walking service platform built with Clean Architecture principles using Kotlin and Spring Boot.

## Overview

WalkDog is a REST API for managing user profiles within a dog walking service ecosystem. The project follows Domain-Driven Design (DDD) and Clean Architecture patterns, providing a solid foundation for a scalable microservices platform.

## Tech Stack

- **Language**: Kotlin
- **Framework**: Spring Boot 3.3.4
- **Build Tool**: Gradle (Kotlin DSL)
- **Database**: PostgreSQL with HikariCP
- **Messaging**: Apache Kafka
- **API Documentation**: SpringDoc OpenAPI (Swagger)
- **Security**: Spring Security 6.x

## Project Structure

```
walkdog-clean/
├── domain/                 # Core domain layer (entities, value objects, events)
├── application/            # Use cases, commands, queries, and ports
├── infrastructure/
│   ├── persistence/        # JPA repositories and database adapters
│   └── messaging/          # Kafka event publishers
├── interfaces/
│   └── restApi/            # REST controllers and DTOs
└── bootstrap/              # Spring Boot application entry point and config
```

## Prerequisites
- Java 17+
- PostgreSQL 12+
- Apache Kafka (optional, for event features)

## Configuration

Set the following environment variables or create an `.env` file:

```bash
# Database
DATABASE_URL=jdbc:postgresql://localhost:5432/walkdog
DATABASE_USERNAME=walkdog
DATABASE_PASSWORD=walkdog
DB_POOL_SIZE=10

# Kafka
KAFKA_BOOTSTRAP_SERVERS=localhost:9092

# Server
PORT=8080
ENVIRONMENT=local

# CORS
CORS_ALLOWED_ORIGINS=http://localhost:3000,http://localhost:8080
```

## Build & Run
```bash
# Build the project
./gradlew clean build

# Run the application
./gradlew bootRun

# Run tests
./gradlew test
```

## API Documentation
```
http://localhost:8080/swagger-ui.html
```

## Monitoring
The following actuator endpoints are available:
- `/actuator/health` - Health checks
- `/actuator/info` - Application info
- `/actuator/metrics` - Application metrics
- `/actuator/prometheus` - Prometheus metrics export

## Architecture
The project implements:
- **Clean Architecture**: Clear separation between domain, application, infrastructure, and interface layers
- **CQRS**: Separation of commands (write) and queries (read) operations
- **Domain-Driven Design**: Rich domain model with aggregates, entities, value objects, and domain events
- **Hexagonal Architecture**: Ports and adapters pattern for external integrations
- **Event-Driven**: Domain events published to Kafka for asynchronous processing
