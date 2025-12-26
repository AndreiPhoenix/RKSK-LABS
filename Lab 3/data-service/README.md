# Data Service

Микросервис для работы с PostgreSQL и управления событиями пользователей.

## Запуск

### Локально:
```
mvn spring-boot:run
```

### В Docker
```
docker-compose up -d
```

# API Endpoints
GET /api/v1/events - Получить все события

POST /api/v1/events - Создать событие

POST /api/v1/events/batch - Создать несколько событий

# Swagger UI
http://localhost:8081/api/swagger-ui.html