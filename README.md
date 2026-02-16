# Simple REST API - Spring Boot

This is a simple REST API built with Spring Boot.

## 🚀 Features

- Get all users
- Get user by ID
- In-memory data (no database)
- Basic REST structure (Controller + Model)

## 🛠️ Technologies

- Java 21
- Spring Boot
- Maven
- Postman (for testing)

## 📌 Endpoints

### Get all users
GET /users

Response:
[
  {
    "id": 1,
    "name": "Javier"
  },
  {
    "id": 2,
    "name": "Juan"
  }
]

## ▶️ Run the project

```bash
./mvnw spring-boot:run