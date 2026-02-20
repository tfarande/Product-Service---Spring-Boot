# 🛒 Product Service – Spring Boot Microservice

A **production-ready Product Management microservice** built using **Spring Boot 3**, **Java 21**, **MySQL**, **Spring Security (JWT)**, and **Swagger/OpenAPI**.

This project demonstrates **real-world backend development practices**, including layered architecture, JWT-based authentication, global exception handling, database integration, and API documentation.

---

## 🚀 Tech Stack

| Category | Technology |
|--------|-----------|
| Language | Java 21 |
| Framework | Spring Boot 3.2.x |
| Build Tool | Maven |
| Database | MySQL 8.x |
| ORM | Spring Data JPA (Hibernate 6) |
| Security | Spring Security + JWT |
| API Docs | Swagger / OpenAPI (springdoc 2.x) |
| Server | Embedded Tomcat |
| Containerization | Docker (optional) |

---

## 📁 Project Structure
```text
product-service/
├── src/main/java/com/example/demo
│ ├── ProductServiceApplication.java
│
│ ├── config
│ │ ├── SwaggerConfig.java
│ │ ├── CorsConfig.java
│ │ └── AsyncConfig.java
│
│ ├── controller
│ │ ├── ProductController.java
│ │ └── AuthController.java
│
│ ├── dto
│ │ ├── request
│ │ │ └── ProductRequestDto.java
│ │ └── response
│ │ └── ProductResponseDto.java
│
│ ├── entity
│ │ ├── BaseAuditEntity.java
│ │ ├── Product.java
│ │ ├── Item.java
│ │ └── User.java
│
│ ├── repository
│ │ ├── ProductRepository.java
│ │ ├── ItemRepository.java
│ │ └── UserRepository.java
│
│ ├── service
│ │ ├── ProductService.java
│ │ └── impl/ProductServiceImpl.java
│
│ ├── security
│ │ ├── JwtTokenProvider.java
│ │ ├── JwtAuthenticationFilter.java
│ │ └── SecurityConfig.java
│
│ ├── exception
│ │ ├── ResourceNotFoundException.java
│ │ ├── ApiErrorResponse.java
│ │ └── GlobalExceptionHandler.java
│
│ └── util
│ └── MapperUtil.java
│
├── src/main/resources
│ └── application.properties
│
├── src/test/java
│ └── ProductServiceApplicationTests.java
│
├── Dockerfile
├── docker-compose.yml
├── pom.xml
└── README.md

```
---

## ⚙️ Application Configuration

### `application.properties`


server.port=8080

## ===============================
## Database Configuration (MySQL)
## ===============================

spring.datasource.url=jdbc:mysql://localhost:3306/productservice
spring.datasource.username=root
spring.datasource.password=root
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

## ===============================
## JPA / Hibernate Configuration
## ===============================

spring.jpa.hibernate.ddl-auto=validate
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

## ===============================
## JWT Configuration
## ===============================

jwt.secret=zest-india-secret-key-very-long-256-bit
jwt.access-token-expiry=900000

## ===============================
## Logging
## ===============================

logging.level.org.springframework.security=INFO
logging.level.org.hibernate.SQL=DEBUG

## 🗄️ Database Schema

### Product Table

```sql
CREATE TABLE product (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(255) NOT NULL,
    created_by VARCHAR(100) NOT NULL,
    created_on TIMESTAMP NOT NULL,
    modified_by VARCHAR(100),
    modified_on TIMESTAMP
);

Item Table

CREATE TABLE item (
    id INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    quantity INT NOT NULL,
    FOREIGN KEY (product_id) REFERENCES product(id)
);

```
## 🔐 Security (JWT)

Stateless authentication using JWT

Token is generated during login

Token must be sent in Authorization header for secured APIs

Swagger and OpenAPI endpoints are publicly accessible

## 📄 Swagger / OpenAPI

Swagger UI is enabled using springdoc-openapi 2.x.

🔗 Swagger UI URL

http://localhost:8080/swagger-ui/index.html

Swagger allows:

API exploration

Request/response testing

JWT authorization via UI

## ▶️ How to Run the Application
### 1️⃣ Start MySQL

Ensure MySQL is running and create the database:
CREATE DATABASE productservice;

### 2️⃣ Build the Project

mvn clean package

### 3️⃣ Run the Application

mvn spring-boot:run

### 🧪 API Testing
Using Swagger UI

1) Open Swagger UI

2) Login using Auth API to get JWT token

3) Click Authorize

4) Paste token in the format:

   Bearer <JWT_TOKEN>

5) Test secured APIs


## Sample Create Product Request
```
{
"productName": "Laptop",
"createdBy": "admin",
"items": [
   {
"itemName": "Mouse",
"quantity": 2
},
{
"itemName": "Keyboard",
"quantity": 1
}
]
}
```
## 🧠 Key Learning Outcomes

Spring Boot 3 + Java 21 usage

JWT-based authentication

Swagger integration with Spring Security

Global exception handling

Clean layered architecture

Real-world debugging and configuration