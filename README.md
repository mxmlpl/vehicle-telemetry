# Vehicle Telemetry

A Spring Boot REST API for ingesting and querying vehicle telemetry events, packaged as a Docker image and deployable to AWS ECS Fargate via Terraform.

## Tech Stack

- **Kotlin** + **Spring Boot 4.2** (Tomcat, Validation, Actuator)
- **Docker** — multi-stage build with Eclipse Temurin 21
- **Terraform** — ECS Fargate + ALB + ECR on AWS
- **GitHub Container Registry** — `ghcr.io/mxmlpl/vehicle-telemetry`

## API

Base path: `/api/v1`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/events` | Ingest a telemetry event |
| `GET` | `/vehicles/{vehicleId}/events` | Fetch all events for a vehicle |

### Event Schema

```json
{
  "vehicleId": "car-123",
  "signal":    "speed",
  "value":     87.5,
  "timestamp": "2026-12-09T12:00:00Z"
}
```

`timestamp` is optional — defaults to the current time.

### Example

```bash
# Ingest an event
curl -X POST http://localhost:8080/api/v1/events \
  -H "Content-Type: application/json" \
  -d '{"vehicleId":"car-1","signal":"speed","value":87.5}'

# Query events
curl http://localhost:8080/api/v1/vehicles/car-1/events
```

## Run Locally

**With Gradle:**
```bash
./gradlew bootRun
```

**With Docker:**
```bash
docker build -t vehicle-telemetry .
docker run -p 8080:8080 vehicle-telemetry
```

App available at `http://localhost:8080`. Health check at `/actuator/health`.

> Data is stored in-memory and lost on restart.

## Deploy to AWS (ECS Fargate)

**Prerequisites:** Terraform, AWS CLI authenticated (`aws login`)

```bash
# 1. Provision infrastructure
terraform init
terraform apply

# 2. Push image to ECR (URL printed by terraform apply)
docker tag vehicle-telemetry <ecr-url>:latest
docker push <ecr-url>:latest
```

Terraform creates:
- ECR repository
- ECS Fargate cluster + service (0.5 vCPU, 1 GB RAM)
- Application Load Balancer (public, port 80)
- CloudWatch log group (7-day retention)

The app URL is printed as `app_url` after `terraform apply`.

## Docker Image

```bash
docker pull ghcr.io/mxmlpl/vehicle-telemetry:latest
```
