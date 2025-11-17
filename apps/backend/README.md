# YAcrm Backend

Mini-CRM backend built with Spring Boot.

## Prerequisites

- Java 17+
- Maven 3.6+
- PostgreSQL (via Docker or local installation)

## Configuration

### 1. Start the Database

Make sure PostgreSQL is running. If using Docker:

```bash
cd ../../infra
docker-compose up -d
```

### 2. Environment Variables

Environment variables are defined in the `.env` file at the backend project root.
A `.env.example` file is provided as a template.

Available variables:
- `DB_HOST`: Database host (default: localhost)
- `DB_PORT`: PostgreSQL port (default: 5432)
- `DB_NAME`: Database name (default: yacrm)
- `DB_USER`: PostgreSQL user (default: yacrm_user)
- `DB_PASSWORD`: PostgreSQL password (default: yacrm_password)
- `SERVER_PORT`: Spring Boot server port (default: 8080)
- `JWT_SECRET`: Secret key for JWT (⚠️ change in production!)
- `JWT_EXPIRATION`: Token validity duration in ms (default: 24h)

## Startup

### With Maven

```bash
./mvnw spring-boot:run
```

### With your IDE

Run the `YAcrmApplication.java` class

## Application Access

- **API**: http://localhost:8080
- **Swagger UI**: http://localhost:8080/swagger-ui.html
- **OpenAPI JSON**: http://localhost:8080/v3/api-docs

## Features

- ✅ JWT Authentication
- ✅ User and team management
- ✅ Contacts CRUD
- ✅ Companies CRUD
- ✅ Deals pipeline (Kanban)
- ✅ WebSocket for real-time updates
- ✅ Automations (email sending)
- ✅ API Documentation (Swagger/OpenAPI)

## Project Structure

```
src/
├── main/
│   ├── java/com/yacinec/YAcrm/
│   │   ├── config/          # Spring configuration
│   │   ├── controller/      # REST controllers
│   │   ├── model/           # JPA entities
│   │   ├── repository/      # Repositories
│   │   ├── service/         # Business logic
│   │   ├── dto/             # Data Transfer Objects
│   │   └── security/        # Security configuration
│   └── resources/
│       └── application.yaml # Spring Boot configuration
└── test/                    # Unit and integration tests
```

## Development

### Database

Hibernate is configured in `ddl-auto: update` mode, which means tables will be created/updated automatically on startup.
In production, use `ddl-auto: validate` and manage migrations with Flyway or Liquibase.

### Logs

SQL logs are enabled in development mode for easier debugging.

## Tests

```bash
./mvnw test
```

## Build

```bash
./mvnw clean package
```

The JAR will be generated in `target/YAcrm-0.0.1-SNAPSHOT.jar`
