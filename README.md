# NOVA Shop — E-commerce Microservices

A portfolio-ready e-commerce system demonstrating service discovery, centralized routing, JWT/RBAC, database-per-service ownership, and an event-driven order workflow.

## Architecture

```text
React storefront ─► API Gateway :8080 ─┬─► User Service ─────► users DB
                                       ├─► Product Service ──► products DB
                                       └─► Order Service ────► orders DB
                                                 │ order-created
Eureka :8761 ◄──────── service registration ─────┤
                                                 ▼
                                               Kafka
                                                 │ inventory-result
                                                 ▼
                                          Inventory Service ─► inventory DB
```

The order service owns order pricing and state. New orders begin as `PENDING`; Kafka decouples order creation from stock reservation. The inventory service locks stock rows to prevent overselling and emits a result event, transitioning the order to `CONFIRMED` or `REJECTED`.

## Stack and features

- Java 21, Spring Boot 3.3, Spring Cloud Gateway and Netflix Eureka
- Spring Security, signed JWTs, BCrypt passwords, `CUSTOMER`/`ADMIN` authorization
- Kafka event workflow with transactional inventory updates
- PostgreSQL per-service databases and versioned Flyway migrations
- React/Vite responsive storefront
- Health endpoints, Docker multi-stage builds, and one-command Compose deployment

## Run it

Prerequisite: Docker Desktop with Compose v2.

```bash
cp .env.example .env
docker compose up --build
```

Open the storefront at <http://localhost:5173>, Eureka at <http://localhost:8761>, or gateway health at <http://localhost:8080/actuator/health>.

Demo administrator: `admin@shop.dev` / `Admin123!`. Change this through `.env` outside local development. Customers can register through `POST /api/auth/register`.

## API overview

| Method | Endpoint | Access |
|---|---|---|
| POST | `/api/auth/register`, `/api/auth/login` | Public |
| GET | `/api/products`, `/api/products/{id}` | Public |
| POST/PUT/DELETE | `/api/products/**` | Admin |
| POST | `/api/orders` | Authenticated |
| GET | `/api/orders`, `/api/orders/{id}` | Owner or admin |
| GET | `/api/inventory/{productId}` | Public demo endpoint |

Example order payload: `{"items":[{"productId":1,"quantity":2}]}`

## Development and interview notes

Run backend checks with `mvn test` from `Backend`; build the UI with `npm run build` from `Frontend`.

- Services own their schemas; there are no cross-service database joins.
- Product prices are resolved server-side, preventing client-side price tampering.
- Pessimistic inventory locking prevents concurrent reservations of the same final units.
- JWT validation happens inside protected services, so gateway bypass does not bypass authorization.
- The asynchronous order lifecycle demonstrates eventual consistency and can evolve into an outbox/Saga design.
