# Multi-Tenant SaaS Backend (Spring Boot 3.x)

A production-ready multi-tenant SaaS backend with microservices, schema isolation, Keycloak authentication, and Kafka-driven events.

## Architecture

```mermaid
graph TD
    Client[Web/Mobile Client] --> Gateway[API Gateway]
    Gateway --> AuthService[Auth Service]
    Gateway --> CoreService[Core Service]
    AuthService <--> Keycloak[Keycloak SSO]
    CoreService --> Kafka[Kafka]
    Kafka --> NotifService[Notification Service]
    CoreService <--> PostgreSQL[(PostgreSQL - Multi-Schema)]
    Gateway <--> Redis[(Redis Cache)]
```

## Features
- **Multi-Tenancy**: Schema-per-tenant isolation using Hibernate `MultiTenantConnectionProvider`.
- **Security**: Keycloak OIDC integration with RBAC.
- **Events**: Kafka for async service communication.
- **API**: OpenAPI 3 specs for all services.
- **Deployment**: Docker Compose & Kubernetes ready.

## Getting Started

### Prerequisites
- Java 17+
- Docker & Docker Compose
- Maven

### Running Locally
1. Start infrastructure:
   ```bash
   docker-compose up -d
   ```
2. Build and run services:
   ```bash
   mvn clean install
   # Run individual services
   java -jar microservices/core-service/target/core-service-1.0.0-SNAPSHOT.jar
   ```

### Tenant Identification
Tenant is identified via `X-Tenant-ID` HTTP header.

## Modules
- `shared-libs`: Common utilities, security, and multi-tenancy logic.
- `api-gateway`: Spring Cloud Gateway for routing.
- `auth-service`: Keycloak user/tenant management.
- `core-service`: Business logic with schema isolation.
- `notification-service`: Kafka event consumer.
