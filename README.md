# employee-service

Simple Spring Boot REST API for learning Java JAR creation, Docker, Jenkins CI, and GKE CD.

## APIs

- `GET /hello`
- `GET /health`
- `GET /employees`

## Build JAR

```bash
mvn clean package
```

## Run Locally

```bash
java -jar target/employee-service-1.0.0.jar
```

Open:

```text
http://localhost:8080/hello
http://localhost:8080/health
http://localhost:8080/employees
```

## Docker Build

```bash
docker build -t employee-service:1.0.0 .
docker run -p 8080:8080 employee-service:1.0.0
```

## Kubernetes

Replace `IMAGE_URL_TO_REPLACE` in `k8s/deployment.yaml` with your Artifact Registry image URL.

```bash
kubectl apply -f k8s/deployment.yaml
kubectl apply -f k8s/service.yaml
kubectl get pods
kubectl get svc
```
