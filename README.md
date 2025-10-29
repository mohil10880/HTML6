# Transaction System (Spring Boot + Hibernate)

This project is a minimal demo of a transaction system using Spring Boot and Hibernate (JPA).
It demonstrates transaction management with rollback using `@Transactional` and includes a small AI module (heuristic-based)
to showcase how you could integrate AI checks (e.g., fraud risk scoring).

## Features
- Create and list accounts
- Transfer money between accounts with atomic transactions and rollback on failure
- Simple AI heuristic module that scores transactions for fraud risk
- H2 in-memory DB by default (easy to run)

## Run locally
1. Build:
```
mvn clean package
```
2. Run:
```
mvn spring-boot:run
```
3. Try endpoints (using curl or Postman):
- Create account: `POST http://localhost:8080/api/accounts` with JSON `{ "owner": "Alice", "balance": 10000 }`
- Create another account for Bob
- Transfer: `POST http://localhost:8080/api/transfer` with `{ "fromAccountId": 1, "toAccountId": 2, "amount": 1000 }`
- List accounts: `GET http://localhost:8080/api/accounts`

## Docker
A simple Dockerfile is included to build the image.

## Notes for resume
- Mention technologies: Spring Boot, Spring Data JPA (Hibernate), H2/Postgres, REST APIs, Transaction Management (`@Transactional`)
- Highlight: implemented rollback on exceptions, added AI-based fraud scoring module (explain it's a prototype/placeholder)
- Improve for production: add integration tests, use a real ML model or external AI service, secure endpoints, add authentication, implement audit logs, and configure a real DB like PostgreSQL.

