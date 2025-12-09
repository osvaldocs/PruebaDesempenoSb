# CoopCredit - Credit Application System

Microservices-based credit management system built with **Hexagonal Architecture** and **Spring Boot 3**.

## Architecture

Two microservices communicating via REST:
- `credit-application-service` (port 8080) - Main API
- `risk-central-mock-service` (port 8081) - Risk evaluation

### Hexagonal Architecture Diagram

```
┌─────────────────────────────────────────────────────────────┐
│                    INFRASTRUCTURE                            │
│  Controllers ────► JPA Adapters ────► REST Client           │
└──────────────────────────┬──────────────────────────────────┘
                           │
               ┌───────────▼───────────┐
               │      APPLICATION      │
               │  Ports IN → Services → Ports OUT             │
               └───────────┬───────────┘
                           │
               ┌───────────▼───────────┐
               │        DOMAIN         │
               │  Affiliate            │
               │  CreditApplication    │
               │  RiskEvaluation       │
               └───────────────────────┘
```

### Microservices Diagram

```
┌──────────────────┐       ┌─────────────────────┐
│  credit-app      │ HTTP  │  risk-central-mock  │
│    :8080         │──────►│      :8081          │
└────────┬─────────┘       └─────────────────────┘
         │ JDBC
    ┌────▼────┐
    │ Postgres│
    │  :5432  │
    └─────────┘
```

## Quick Start

```bash
# Run everything with Docker
docker-compose up -d

# Or run locally
docker-compose up -d db              # Start DB
cd risk-central-mock-service && mvn spring-boot:run  # Terminal 1
cd .. && mvn spring-boot:run         # Terminal 2
```

**URLs:**
- API: http://localhost:8080
- Health: http://localhost:8080/actuator/health

## Roles and Flow

| Role | Access |
|------|--------|
| `ROLE_ADMIN` | Full access, create affiliates |
| `ROLE_ANALYST` | Review applications |
| `ROLE_AFFILIATE` | Create own applications |

**Default Users** (password: `password123`):
- `admin` / `analyst1` / `affiliate1`

### Credit Application Flow

1. Affiliate submits application → Status: `PENDING`
2. System validates: affiliate active, debt-to-income ≤40%, amount ≤20x salary
3. Calls Risk Service → Gets score (0-100)
4. Score ≥60 → `APPROVED` | Score <60 → `REJECTED`

## API Endpoints

| Method | Endpoint | Auth |
|--------|----------|------|
| POST | `/auth/login` | None |
| POST | `/api/affiliates` | ADMIN |
| POST | `/api/credit-applications` | AFFILIATE, ADMIN |

## Postman Collection

```json
{
  "info": {"name": "CoopCredit API"},
  "item": [
    {
      "name": "Login",
      "request": {
        "method": "POST",
        "url": "http://localhost:8080/auth/login",
        "header": [{"key": "Content-Type", "value": "application/json"}],
        "body": {"mode": "raw", "raw": "{\"username\":\"admin\",\"password\":\"password123\"}"}
      }
    },
    {
      "name": "Create Affiliate",
      "request": {
        "method": "POST",
        "url": "http://localhost:8080/api/affiliates",
        "header": [
          {"key": "Content-Type", "value": "application/json"},
          {"key": "Authorization", "value": "Bearer {{token}}"}
        ],
        "body": {"mode": "raw", "raw": "{\"name\":\"John Doe\",\"document\":\"12345678\",\"email\":\"john@mail.com\",\"salary\":3000000,\"active\":true}"}
      }
    },
    {
      "name": "Create Credit Application",
      "request": {
        "method": "POST",
        "url": "http://localhost:8080/api/credit-applications",
        "header": [
          {"key": "Content-Type", "value": "application/json"},
          {"key": "Authorization", "value": "Bearer {{token}}"}
        ],
        "body": {"mode": "raw", "raw": "{\"affiliateId\":1,\"amount\":5000000,\"term\":24}"}
      }
    }
  ]
}
```

## Tech Stack

Spring Boot 3.4 | Java 17 | PostgreSQL 15 | JWT | Flyway | MapStruct | Docker

## Project Structure

```
com.coopcredit.credit/
├── domain/
│   ├── model/           # Pure domain entities
│   └── dto/             # Commands (Inputs) & Responses (Outputs)
├── application/         # Use cases & ports
└── infrastructure/      # Controllers, JPA, Security
```
