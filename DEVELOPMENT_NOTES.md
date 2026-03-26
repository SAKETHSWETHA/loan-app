# Development Notes

## Approach

Implemented a layered Spring Boot architecture separating Controller, Service, Domain, and Repository layers.

## Key Design Decisions

* Used BigDecimal for all financial calculations to ensure precision
* Created utility class for EMI calculation
* Applied clean separation of validation and business logic
* Used enums for fixed categories (risk, employment, status)

## Assumptions

* No database required; used in-memory repository
* One offer per application as specified
* Interest rate is annual

## Trade-offs

* In-memory storage instead of persistent DB
* Simplified audit logging

## Improvements (Future)

* Add DB (PostgreSQL)
* Add Swagger API docs
* Add logging & monitoring
* Add Kafka for audit events
* Improve validation using @Valid annotations