# AI Reel-to-Cart Widget (MVP)

## Monorepo Layout

- `apps/backend` — Spring Boot backend (Java 21)
- `apps/widget` — Lit-based storefront widget (planned in Step 4)
- `docs` — architecture and API docs
- `scripts` — local developer scripts

## Step 1 Status

Implemented backend scaffold:
- Spring Boot app bootstrap
- OpenAPI setup (`/swagger-ui.html`)
- global error response contract
- domain model skeleton (clean architecture-aligned packages)
- in-memory queue abstraction implementation
- Flyway baseline migration for MVP tables
- Docker Compose for PostgreSQL + Redis
- `.env.example` for secrets/config

## Run locally

```bash
docker compose up -d
cd apps/backend
mvn spring-boot:run
```

Ping endpoint:

```bash
curl http://localhost:8080/api/system/ping
```

## Test

```bash
cd apps/backend
mvn test
```
