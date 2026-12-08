# ADR 001: Use a modular monolith for the course prototype

- Status: Accepted for the prototype
- Date: 2026-12-08

## Context

The application needs asset CRUD, inventory analytics, a browser UI, and an optional Copilot Studio connection. The individual course project needs a simple local setup and a single deployable artifact.

## Decision

Package the feature areas in one Spring Boot application, separated by Java packages, and use a relational database for asset records.

## Consequences

This keeps deployment and data consistency simple and allows package-level separation. A single process also shares a failure boundary and cannot scale features independently. Reassess the boundary if traffic or deployment needs change.
