# Asset Insight

An individual Java/Spring Boot project for tracking organizational IT assets and supporting inventory analysis with a configurable Microsoft Copilot Studio integration.

## What it does

- Create, read, update, and delete IT asset records.
- Track asset tag, name, category, status, assignee, location, dates, and recorded purchase value.
- Summarize inventory counts and maintenance-date gaps.
- Provide a browser dashboard and a REST API.
- Send a user question plus minimized asset context to a configured Copilot Studio HTTP endpoint.

## Status

This repository contains the complete individual project implementation, its test suite, documentation, CI workflow, and manual deployment workflow. The Copilot Studio connector uses a documented HTTP contract and environment-based configuration. See the [quality gates](docs/quality-and-evidence.md) for automated checks and performance targets.

## Quick start

Requirements: Java 21 and Maven 3.6.3+. Start locally with the in-memory H2 profile:

```bash
mvn clean verify
mvn spring-boot:run
```

Visit `http://localhost:8080`. For MySQL and containers, follow [installation](docs/installation.md).

## Repository map

- `src/main/java`: API, persistence, analytics, and AI adapter.
- `src/main/resources/static`: dashboard.
- `src/test/java`: integration tests.
- `.github/workflows/ci.yml`: CI test/package/container-build job.
- `docs/`: architecture, installation, API, user, demo, performance, and evidence guides.

## API overview

- `/api/assets` CRUD
- `/api/analytics/summary` inventory metrics
- `/api/assistant/status` Copilot configuration status
- `/api/assistant/ask` AI query endpoint

See [API reference](docs/api.md).

## Individual contribution

I designed and implemented the asset data model, REST API, analytics, browser dashboard, Copilot Studio adapter, integration tests, documentation, CI workflow, and deployment scaffolding.

## Limitations

Authentication and authorization are not implemented. Do not expose this prototype publicly or use real employee data. `ddl-auto=update` is for the course prototype; use database migrations and `validate` in production. The Copilot endpoint contract must be secured and tested in the actual tenant.
