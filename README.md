# Employee Service Backend

Spring Boot REST API for managing employee service requests.

## Run locally

```powershell
.tools\jdk\jdk-17.0.19+10\bin\java.exe -jar target\employee-service-backend-1.0.0.jar
```

The API runs on `http://localhost:8080` by default.

## Endpoints

- `GET /api/requests`
- `POST /api/requests`
- `PATCH /api/requests/{id}/status`
- `DELETE /api/requests/{id}`
- `GET /actuator/health`

