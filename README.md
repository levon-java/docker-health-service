# Docker Health Service

Небольшое Spring Boot приложение с endpoint для проверки состояния сервиса.

## Функциональность

Сервис предоставляет endpoint для проверки доступности приложения.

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

# Локальный запуск

## Требования

- Java 21
- Docker
- Kubernetes (для запуска в кластере)

---

## Запуск приложения локально

```bash
./gradlew bootRun
```

Проверка:

```bash
curl http://localhost:8000/health/
```

Ответ:

```json
{
  "status": "OK"
}
```

---

# Тесты

Запуск тестов:

```bash
./gradlew test
```

---

# Docker

## Сборка Docker-образа

Для Mac с ARM64 (M1/M2) образ собирается под архитектуру AMD64:

```bash
docker build \
  --platform linux/amd64 \
  -t pelfegor/docker-health-service:1.0.0 .
```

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

Ответ:

```json
{
  "status": "OK"
}
```

---

# Docker Hub

Docker image опубликован:

```
pelfegor/docker-health-service:1.0.0
```

---

# Kubernetes

Kubernetes manifests находятся в директории:

```
k8s/
├── deployment.yaml
├── service.yaml
└── ingress.yaml
```

## Используемые Kubernetes ресурсы

- Deployment
    - 2 реплики приложения
    - Liveness probe
    - Readiness probe

- Service
    - ClusterIP
    - Балансировка запросов между Pod

- Ingress
    - Nginx Ingress Controller
    - Host: `arch.homework`

---

## Развертывание в Kubernetes

Применить все манифесты:

```bash
kubectl apply -f k8s/
```

Проверить Deployment:

```bash
kubectl get deployments
```

Проверить Pod:

```bash
kubectl get pods
```

Ожидаемый результат:

```
docker-health-service   2/2
```

---

## Локальная настройка Minikube

Запустить Ingress Controller:

```bash
minikube tunnel
```

Добавить в `/etc/hosts`:

```
127.0.0.1 arch.homework
```

Проверка сервиса:

```bash
curl http://arch.homework/health/
```

Ответ:

```json
{
  "status": "OK"
}
```

---

## Удаление Kubernetes ресурсов

```bash
kubectl delete -f k8s/
```

---

# Стек технологий

- Java 21
- Spring Boot 3.5
- Gradle
- Docker
- Kubernetes
- Nginx Ingress Controller
- Minikube