# Quality gates and verification

## Automated test suite

The project includes eight API integration tests covering asset creation and listing, duplicate tags, missing records, required-field validation, update and delete behavior, analytics, assistant configuration status, and the assistant's unavailable-configuration response. Run the suite with `mvn clean verify`.

## Continuous integration

The GitHub Actions CI workflow runs `mvn clean verify` for pushes and pull requests, uploads Surefire and JaCoCo reports, and builds the Docker image. The JaCoCo Maven plugin writes its report to `target/site/jacoco/`.

## Performance acceptance profile

The k6 script in `docs/performance-test.js` ramps to 10 virtual users and checks the asset-list and analytics endpoints. Its acceptance thresholds are fewer than 1% failed requests and a p95 response time below 1,000 milliseconds. `docs/performance-plan.md` describes representative data sizes, warm-up, duration, resource measures, and reporting requirements.

## Release and security review

The manual Azure workflow requires an explicit dispatch and confirmation value. Review the generated build, test, and coverage reports before deployment. For a production release, add authentication and role-based authorization, review employee-data access, configure secret management and HTTPS, use versioned database migrations, and approve the Copilot data-retention and tenant settings.
