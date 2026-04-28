# Ecommerce Order API

Runnable order-management API with order creation, cancellation, and event history.

## Run

```bash
mvn spring-boot:run
```

Open `http://localhost:8080`.

## Tech Stack

- Java 21
- Spring Boot 3.5.x
- Spring Web and Bean Validation
- In-memory order/event store for the first version

## What I Am Learning

- Order lifecycle modeling.
- Domain-event thinking.
- API validation and state updates.

## APIs

- `GET /api/orders`
- `POST /api/orders`
- `PATCH /api/orders/{id}/cancel`
- `GET /api/orders/events`
