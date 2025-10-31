# Employee Management System (Spring Boot + H2 + JWT + Swagger)

## Overview

The **Employee Management System** is a modular Spring Boot application built using **Java 8**, **H2 Database**, **JWT-based Authentication**, and **Swagger API Documentation**.
It follows a **microservices architecture** consisting of two independent services:

1. **User Service** – Handles user registration, authentication, and JWT generation.
2. **Employee Service** – Manages CRUD operations for employee records.

Both services are secured, modular, and communicate through REST APIs.

---

## Technologies Used

* **Java 8**
* **Spring Boot 2.x**
* **Spring Security (JWT)**
* **Spring Web**
* **Spring Data JPA**
* **H2 Database (In-Memory)**
* **Swagger / Springdoc OpenAPI**
* **Maven**

---

##  Architecture

```
├── employee-management-system/
│
├── user-service/
│   ├── src/main/java/com/example/user_service/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── config/
│   ├── resources/
│   │   └── application.properties
│
├── employee-service/
│   ├── src/main/java/com/example/employee_service/
│   │   ├── controller/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── service/
│   │   └── config/
│   ├── resources/
│   │   └── application.properties
│
└── pom.xml
```

---

## Features

**JWT Authentication** for secure access
**User Registration & Login**
**CRUD Operations for Employees**
**Email-based Authentication**
**In-memory H2 Database** (auto-created schema)
**Swagger UI** for easy API testing
**Exception Handling & Validation**

---

##  How to Run the Project

### Prerequisites

* Java 8+
* Maven 3.6+
* Git

---

### Clone the Repository

```bash
git clone https://github.com/<your-github-username>/employee-management-system.git
cd employee-management-system
```

---

### Build and Run Services

#### Start User Service

```bash
cd user-service
mvn spring-boot:run
```

Access User Service Swagger UI:
[http://localhost:8081/swagger-ui.html]

---

#### Start Employee Service

```bash
cd employee-service
mvn spring-boot:run
```

Access Employee Service Swagger UI:
[http://localhost:8082/swagger-ui.html]

---

## 🧾 Default Users (H2 Data)

The H2 database initializes automatically when the application starts.
You can access the H2 console for user at:

```
http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:userdb
Username: sa
Password:
```

The H2 database initializes automatically when the application starts.
You can access the H2 console for employee at:

```
http://localhost:8082/h2-console
JDBC URL: jdbc:h2:mem:employeedb
Username: sa
Password:
```

---

## Authentication Flow

1. **Register User:**
   `POST /api/auth/register`

2. **Login User:**
   `POST /api/auth/login`
   → Returns a **JWT Token**

3. **Access Protected APIs:**
   Include JWT token in the header:
   `Authorization: Bearer <token>`

---

## API Documentation (Swagger)

Each microservice provides Swagger UI for easy testing.

* **User Service:** [http://localhost:8081/swagger-ui.html]
* **Employee Service:** [http://localhost:8082/swagger-ui.html]

---

##  H2 Database Notes

* **No manual schema.sql** is required.
* Spring Boot automatically creates the database schema based on JPA entities.
* To persist data temporarily between runs, add this line in `application.properties`:

  ```
  spring.datasource.url=jdbc:h2:file:./data/testdb
  ```

---

## Example Users

| Username | Password | Email                                     |
| -------- | -------- | ----------------------------------------- |
| admin    | admin123 | [admin@example.com] |
| user     | user123  | [user@example.com]  |

---

##  Developer Guide

To import the project into an IDE:

1. Open **IntelliJ IDEA** or **Eclipse**.
2. Select **Import Project → Maven Project**.
3. Run each microservice separately.
4. Use Swagger UI or Postman to test APIs.

---


