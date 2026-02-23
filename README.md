# Koerber Assignment – Inventory & Order Microservices

## Tech Stack

- Java 17 (project developed using Java 19)
- Spring Boot
- Spring Data JPA
- OpenFeign
- H2 Database
- Liquibase
- Maven
- JUnit 5, Mockito
- Swagger (OpenAPI)

---

## Project Overview

This project contains two microservices:

### Inventory Service
- Stores product batches
- Returns inventory by product
- Reduces stock using FEFO (First Expiry First Out)

### Order Service
- Accepts order requests
- Calls Inventory Service to reserve stock
- Saves the order in its own database

Each service has its own H2 database and runs independently.

---

## How to Run

Clone the repository:

```bash
git clone https://github.com/hemasundharpv/koerber-assignment.git
cd koerber-assignment
```

Build the project:

```bash
mvn clean install
```

Start both applications separately.

Inventory Service runs on:
```
http://localhost:8081
```

Order Service runs on:
```
http://localhost:8082
```

---

## H2 Console

Inventory DB:
```
http://localhost:8081/h2-console
```

Order DB:
```
http://localhost:8082/h2-console
```

Tables and sample data are loaded automatically using Liquibase at startup.

---

## Swagger UI

Inventory Service:
```
http://localhost:8081/swagger-ui.html
```

Order Service:
```
http://localhost:8082/swagger-ui.html
```

---

## Sample APIs

### GET /inventory/{productId}

```json
{
  "productId": 1004,
  "productName": "Headphones",
  "batches": [
    {
      "batchId": 6,
      "quantity": 27,
      "expiryDate": "2026-06-06"
    }
  ]
}
```

---

### POST /order

Request:

```json
{
  "productId": 1004,
  "quantity": 3
}
```

Response:

```json
{
  "orderId": 1771757977725,
  "productId": 1004,
  "productName": "Headphones",
  "quantity": 3,
  "status": "PLACED",
  "message": "Order placed successfully"
}
```

---

## Order Flow

1. Client sends `POST /order`
2. Order Service calls Inventory Service
3. Inventory is reduced
4. Order is stored in the database

---

## Running Tests

```bash
mvn test
```

Includes:
- Unit tests for service layer
- Integration tests using H2

---

## Notes

- Java 17 compatible
- Separate database per service
- Liquibase used for schema and data loading
- Clean layered architecture

---

## Author
Hemasundhar Pujari