# Architecture overview

```mermaid
flowchart LR
    User[IT asset manager] --> Web[Browser dashboard]
    Web --> Api[Spring Boot REST API]
    Api --> Db[(MySQL database)]
    Api --> Agent[Copilot Studio HTTP integration]
```

The asset API owns validation and persistence. Analytics derives simple inventory summaries from stored records. The assistant adapter sends the question and limited asset context to the configured Copilot endpoint and marks answers for human review. External AI access is optional and the application returns an explicit unavailable response when unconfigured.

Key quality trade-off: this simple modular monolith keeps deployment and local operation manageable for a course prototype, while package boundaries separate asset management, analytics, and assistant integration. The initial implementation lacks authentication and scale testing, so it must not be treated as production-ready.
