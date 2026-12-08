# Performance and reliability test plan

Report performance with a defined environment, representative data, and a fixed request mix. Use this procedure to produce repeatable measurements.

1. Build the container and run MySQL with the same resource limits intended for the evaluation.
2. Seed 100, 1,000, and 10,000 representative asset rows; do not use personal data.
3. Use k6, JMeter, or Gatling to execute list, get, create, and analytics requests with 1, 10, and 25 concurrent virtual users for at least five minutes after a warm-up period.
4. Record median, p95, p99 response time, throughput, error rate, CPU, and memory. Include request mix, machine size, database version, and commit SHA.
5. Exercise Copilot timeout and unavailable responses. Confirm the application returns a bounded error and does not expose credentials or raw vendor error text.
6. Establish service targets with stakeholders before comparing results. Do not infer production suitability from a local laptop run.
