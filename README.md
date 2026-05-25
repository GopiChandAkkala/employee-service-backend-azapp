# Employee Service Backend AZAPP

Spring Boot backend for an Employee Service Request Portal. This API manages service requests raised by employees and exposes endpoints for creating, listing, updating status, and deleting requests.

This repository is designed for practicing GitHub Actions CI/CD with a Java backend and Azure App Service style deployment.

## Architecture

```mermaid
flowchart LR
    User["User / Employee"] --> Frontend["React + Vite Frontend"]
    Frontend -->|HTTP JSON API| Backend["Spring Boot REST API"]
    Backend --> Repository["Spring Data JPA Repository"]
    Repository --> Database["H2 In-Memory Database"]
    Backend --> Health["Spring Boot Actuator Health"]

    GitHub["GitHub Repository"] --> Actions["GitHub Actions"]
    Actions --> Build["Maven Build"]
    Actions --> Tests["Tests / Validation"]
    Actions --> Deploy["Azure App Service Deployment"]
```

## Tech Stack

- Java 17
- Spring Boot 3.3.2
- Spring Web
- Spring Data JPA
- Jakarta Validation
- H2 in-memory database
- Spring Boot Actuator
- Maven
- GitHub Actions
- Azure App Service target deployment

## Features

- Create employee service requests
- List all service requests
- Update request status
- Delete requests
- Validate required fields
- Health endpoint for deployment checks
- CORS enabled for frontend integration

## API Endpoints

Base URL:

```text
http://localhost:8080
```

| Method | Endpoint | Description |
| --- | --- | --- |
| `GET` | `/api/requests` | List all service requests |
| `POST` | `/api/requests` | Create a new service request |
| `PATCH` | `/api/requests/{id}/status` | Update request status |
| `DELETE` | `/api/requests/{id}` | Delete a service request |
| `GET` | `/actuator/health` | Check application health |

## Request Payload

Create request:

```json
{
  "employeeName": "Gopi",
  "title": "Laptop issue",
  "description": "Laptop is not starting"
}
```

Update status:

```json
{
  "status": "IN_PROGRESS"
}
```

Supported statuses:

- `OPEN`
- `IN_PROGRESS`
- `RESOLVED`
- `CLOSED`

## Local Development

Run with Maven:

```powershell
mvn spring-boot:run
```

Build the jar:

```powershell
mvn clean package
```

Run the packaged application:

```powershell
java -jar target/employee-service-backend-1.0.0.jar
```

The backend starts on:

```text
http://localhost:8080
```

Health check:

```text
http://localhost:8080/actuator/health
```

## Configuration

The default port is configured in `src/main/resources/application.yml`.

```yaml
server:
  port: ${PORT:8080}
```

This allows platforms like Azure App Service to provide the port through an environment variable.

## GitHub Actions Practice Ideas

Recommended workflow stages:

1. Checkout repository
2. Set up Java 17
3. Cache Maven dependencies
4. Run `mvn clean package`
5. Upload the jar as a build artifact
6. Deploy to Azure App Service
7. Validate `/actuator/health`

Example workflow file location:

```text
.github/workflows/backend-ci-cd.yml
```

## Related Repository

Frontend repository:

```text
employee-service-frontend-azapp
```

