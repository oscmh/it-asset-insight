# Installation and deployment

## Local development (H2)

Requirements: Java 21 and Maven 3.6.3 or later. From the repository root:

```bash
mvn clean verify
mvn spring-boot:run
```

Open `http://localhost:8080`. The default profile uses an in-memory H2 database; records reset when the process stops.

## MySQL with Docker Compose

1. Copy `.env.example` to `.env` and set strong local secrets. Keep `.env` out of Git.
2. Run `docker compose up --build`.
3. Open `http://localhost:8080`.
4. Stop with `docker compose down`. Use `docker compose down -v` only when you intend to delete the local database volume.

## Copilot Studio connection

The application expects an HTTP endpoint configured as `COPILOT_STUDIO_ENDPOINT` that accepts `{ "question": "...", "assetContext": "..." }` and returns `{ "answer": "..." }`. Configure the Copilot Studio agent or a secured flow/custom connector to implement this contract. Set `COPILOT_STUDIO_BEARER_TOKEN` if the endpoint requires a bearer token. Store secrets in the deployment secret manager; never commit them. Verify the connector's authentication, data retention, tenant access, and response schema before enabling it for real asset records. The application does not create a Copilot Studio agent or provision a tenant.

## Production readiness

This is a demonstrator, not a production deployment. Before production, add organization-approved authentication and role-based authorization, HTTPS, secret rotation, database migrations, audit policy, privacy review, backup/restore testing, threat modeling, and load testing. Replace Hibernate schema updates with versioned migrations.
