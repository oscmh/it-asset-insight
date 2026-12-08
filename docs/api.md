# API reference

Base URL: `http://localhost:8080`

All request and response bodies use JSON. Validation errors and application errors use `application/problem+json`.

## Assets

| Method | Path | Purpose | Success |
|---|---|---|---|
| GET | `/api/assets` | List assets; optional `?status=ASSIGNED` | 200 |
| GET | `/api/assets/{id}` | Read one asset | 200 |
| POST | `/api/assets` | Create an asset | 201 |
| PUT | `/api/assets/{id}` | Replace asset fields | 200 |
| DELETE | `/api/assets/{id}` | Delete an asset | 204 |

Example create request:

```json
{
  "assetTag":"LT-1042", "name":"Developer Laptop", "category":"Computer",
  "status":"ASSIGNED", "assignedTo":"Jordan Lee", "location":"HQ - Floor 2",
  "purchaseDate":"2025-08-15", "lastMaintenanceDate":"2026-09-10", "purchaseValue":1299.00
}
```

Statuses: `IN_STOCK`, `ASSIGNED`, `IN_REPAIR`, `RETIRED`. Asset tags must be unique. Required fields are `assetTag`, `name`, `category`, and `status`.

## Analytics

`GET /api/analytics/summary` returns total inventory, counts by status, count without a maintenance date, and sum of recorded purchase values. Purchase value is a recorded historical amount, not a current valuation.

## AI assistant

`GET /api/assistant/status` returns whether a Copilot endpoint is configured. `POST /api/assistant/ask` accepts `{ "question": "..." }`. Answers set `requiresHumanReview` to true. If the integration is not configured, the service returns 503. If it is unavailable, it returns 502. The endpoint sends a minimal asset summary, not full payment, personnel, or authentication information, to the configured integration.
