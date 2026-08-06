# Docker Health Service

Небольшое Spring Boot приложение с endpoint для проверки состояния сервиса.
## Функциональность

Сервис предоставляет один endpoint для проверки доступности приложения.

### Request

```http
GET /health/
```

### Response

```json
{
  "status": "OK"
}
```

---

## Требования

- Java 21
- Docker

---

## Локальный запуск

```bash
./gradlew bootRun
```

Проверка:

```bash
curl http://localhost:8000/health/
```

Ответ:

```json
{"status":"OK"}
```

---

## Запуск тестов

```bash
./gradlew test
```

---

## Сборка Docker-образа

Для Mac M1/M2 используется сборка под AMD64:

```bash
docker build \
  --platform linux/amd64 \
  -t pelfegor/docker-health-service:1.0.0 .
```

---

## Запуск контейнера

```bash
docker run \
  --rm \
  --platform linux/amd64 \
  -p 8000:8000 \
  pelfegor/docker-health-service:1.0.0
```

Проверка:

```bash
curl http://localhost:8000/health/
```

---

## Docker Hub

Образ опубликован в Docker Hub:

```
pelfegor/docker-health-service:1.0.0
```

---

## Стек технологий

- Java 21
- Spring Boot 3.5
- Gradle
- Docker