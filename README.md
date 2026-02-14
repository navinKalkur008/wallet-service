# Wallet Service

A RESTful Wallet API built using Spring Boot that supports deposit and withdrawal operations with proper concurrency handling.

---

## 🚀 Tech Stack

- Java 17
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Liquibase
- Docker & Docker Compose
- Maven

---

## 📦 Features

- Deposit money into wallet
- Withdraw money from wallet
- Auto-create wallet on first deposit
- Balance retrieval
- Concurrency-safe updates using pessimistic locking
- Global exception handling
- Input validation

---

## 🐳 Running the Application (Docker)

Make sure Docker is installed.

From project root directory:

```bash
docker compose up --build

## Application will start at

http://localhost:8080

📌 API Endpoints
1️⃣ Deposit / Withdraw

POST

http://localhost:8080/api/v1/wallets
Request Body
{
  "walletId": "550e8400-e29b-41d4-a716-446655440000",
  "operationType": "DEPOSIT",
  "amount": 1000
}
Operation Types

DEPOSIT

WITHDRAW

Responses

200 OK → Returns updated balance

400 Bad Request → Insufficient funds / validation error

404 Not Found → Wallet not found (withdraw before deposit)

2️⃣ Get Wallet Balance

GET

http://localhost:8080/api/v1/wallets/{walletId}

Example:

http://localhost:8080/api/v1/wallets/550e8400-e29b-41d4-a716-446655440000
🔐 Concurrency Handling

To ensure safe balance updates under high load:

@Transactional is used

PESSIMISTIC_WRITE locking is applied

Database row-level locking prevents race conditions

This guarantees consistent balance updates even under concurrent requests.

⚠️ Error Handling

Global exception handling returns meaningful responses:

400 – Insufficient funds

404 – Wallet not found

400 – Invalid request body

500 – Unexpected server error

🧪 Testing

You can test using:

Postman

cURL

Any REST client

👨‍💻 Author

Naveen Kalkur
Java Backend Developer
2 years experience in Spring Boot & Hibernate