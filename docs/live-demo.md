# Live demo runbook (5-7 minutes)

## Before the demo

- Run `docker compose up --build` or `mvn spring-boot:run` with Java 21/Maven available.
- Open `http://localhost:8080`.
- To demonstrate the AI question flow, configure a real Copilot Studio endpoint matching the documented HTTP contract. The assistant status badge confirms the connector is configured before the demonstration begins.
- Use fictional asset records only.

## Walkthrough

1. Show the inventory and empty-state behavior.
2. Add a fictional laptop and show validation/duplicate handling.
3. Explain the status and maintenance summary cards.
4. Show the API reference and the Spring Boot/MySQL architecture.
5. If Copilot is connected, ask “Which assets are in repair?” and inspect the returned answer and human-review marker. Confirm that the answer is advisory.
6. Show the CI workflow and its corresponding test report.

## Talking points

The system centralizes asset identity, assignment, status, location, and maintenance metadata. The AI assistant is isolated behind a small adapter so I can replace or test the integration separately. The current demonstrator does not provide authentication or production access controls.
