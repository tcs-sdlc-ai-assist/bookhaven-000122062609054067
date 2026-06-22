# BookHaven Library Management System

## Overview

BookHaven is a full-featured library management system built with Spring Boot and PostgreSQL. It provides RESTful APIs for managing books, copies, loans, holds, fines, and users with role-based access control.

## Tech Stack

- **Language:** Java 21
- **Framework:** Spring Boot 3.2.5
- **Database:** PostgreSQL 16
- **ORM:** Spring Data JPA / Hibernate
- **Migrations:** Flyway
- **Build Tool:** Gradle 8.5 (Kotlin DSL)
- **API Docs:** SpringDoc OpenAPI (Swagger UI)
- **Containerization:** Docker & Docker Compose

## Prerequisites

- **Java 21** (Eclipse Temurin recommended)
- **Docker** and **Docker Compose** (for containerized deployment)
- **PostgreSQL 16** (only if running outside Docker)

## Quick Start

The fastest way to run the entire stack is with Docker Compose:

```bash
docker compose up
```

This starts both the PostgreSQL database and the application. The API is available at `http://localhost:8080`.

To run in detached mode:

```bash
docker compose up -d
```

To stop and remove containers:

```bash
docker compose down
```

## Development

### Running with a local PostgreSQL

1. Start a local PostgreSQL instance (or use the Docker Compose `db` service):

   ```bash
   docker compose up -d db
   ```

2. Set the required environment variables (or copy `.env.example` to `.env` and adjust):

   ```bash
   export DB_URL=jdbc:postgresql://localhost:5432/bookhaven
   export DB_USERNAME=bookhaven
   export DB_PASSWORD=bookhaven
   ```

3. Run the application with the Gradle wrapper:

   ```bash
   ./gradlew bootRun
   ```

The application starts on `http://localhost:8080`. Flyway migrations run automatically on startup.

### Building a JAR

```bash
./gradlew bootJar
```

The output JAR is located at `build/libs/bookhaven-0.0.1-SNAPSHOT.jar`.

## API Endpoints

| Method | Endpoint                  | Description                  |
|--------|---------------------------|------------------------------|
| GET    | `/health`                 | Health check                 |
| GET    | `/api/v1/books`           | List all books (paginated)   |
| POST   | `/api/v1/books`           | Add a new book               |
| GET    | `/api/v1/books/{id}`      | Get book by ID               |
| PUT    | `/api/v1/books/{id}`      | Update a book                |
| DELETE | `/api/v1/books/{id}`      | Delete a book                |
| GET    | `/api/v1/copies`          | List all copies              |
| POST   | `/api/v1/copies`          | Register a new copy          |
| POST   | `/api/v1/loans`           | Borrow a copy                |
| PUT    | `/api/v1/loans/{id}/return` | Return a borrowed copy     |
| GET    | `/api/v1/loans`           | List loans                   |
| POST   | `/api/v1/holds`           | Place a hold on a book       |
| DELETE | `/api/v1/holds/{id}`      | Cancel a hold                |
| GET    | `/api/v1/holds`           | List holds                   |
| GET    | `/api/v1/fines`           | List fines                   |
| PUT    | `/api/v1/fines/{id}/pay`  | Pay a fine                   |
| GET    | `/api/v1/users`           | List users                   |
| POST   | `/api/v1/users`           | Create a user                |

Swagger UI is available at `http://localhost:8080/swagger-ui.html` when the application is running.

## Default Credentials

The following seed accounts are available for testing:

| Email                    | Password    | Role   |
|--------------------------|-------------|--------|
| admin@bookhaven.com      | admin123    | ADMIN  |
| staff@bookhaven.com      | staff123    | STAFF  |
| member1@example.com      | member123   | MEMBER |

## License

This project is **private and proprietary**. All rights reserved. Unauthorized copying, distribution, or modification is strictly prohibited.
