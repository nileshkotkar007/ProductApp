# ProductApp 🛒

A RESTful API built with **Spring Boot 3** and **PostgreSQL** to perform full CRUD operations on **Products** and their associated **Items**.

---

## 🏗️ Architecture

```
com.productApp
├── controller/       # REST endpoints (HTTP layer)
│   ├── ProductController.java
│   └── ItemController.java
├── service/          # Business logic interfaces
│   ├── ProductService.java
│   └── ItemService.java
├── serviceImpl/      # Business logic implementations
│   ├── ProductServiceImpl.java
│   └── ItemServiceImpl.java
├── repository/       # JPA data access layer
│   ├── ProductRepository.java
│   └── ItemRepository.java
├── model/            # JPA entities (DB tables)
│   ├── Product.java
│   └── Item.java
└── exception/        # Global error handling
    ├── ResourceNotFoundException.java
    ├── ErrorResponse.java
    └── GlobalExceptionHandler.java
```

### Layer Flow
```
HTTP Request → Controller → Service (Interface) → ServiceImpl → Repository → PostgreSQL DB
                                                                              ↓
HTTP Response ←────────────────────────────────────────────────────── Entity / Exception
```

---

## 🗄️ Database Schema

```sql
CREATE TABLE product (
    id           INT PRIMARY KEY AUTO_INCREMENT,
    product_name VARCHAR(255) NOT NULL,
    created_by   VARCHAR(100) NOT NULL,
    created_on   TIMESTAMP    NOT NULL,
    modified_by  VARCHAR(100),
    modified_on  TIMESTAMP
);

CREATE TABLE item (
    id         INT PRIMARY KEY AUTO_INCREMENT,
    product_id INT NOT NULL,
    quantity   INT NOT NULL,
    FOREIGN KEY (product_id) REFERENCES product(id)
);
```

---

## ⚙️ Tech Stack

| Technology       | Version  |
|------------------|----------|
| Java             | 17       |
| Spring Boot      | 3.5.x    |
| Spring Data JPA  | 3.x      |
| Spring Security  | Disabled (dev) |
| PostgreSQL       | 42.x     |
| Hibernate        | 6.x      |
| Maven            | 3.x      |

---

## 🚀 Setup Instructions

### Prerequisites
- Java 17+
- Maven 3.6+
- PostgreSQL installed and running

### 1. Clone the Repository
```bash
git clone https://github.com/your-username/ProductApp.git
cd ProductApp
```

### 2. Create the Database
Connect to PostgreSQL and run:
```sql
CREATE DATABASE productApp_d;
```

### 3. Configure Database Credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/productApp_d
spring.datasource.username=postgres
spring.datasource.password=your_password
```

### 4. Run the Application
```bash
.\mvnw.cmd spring-boot:run        # Windows
./mvnw spring-boot:run            # macOS/Linux
```

The app starts at: `http://localhost:8080`

> Tables are auto-created on first run via `spring.jpa.hibernate.ddl-auto=update`

---

## 📡 API Endpoints

### Product Endpoints

| Method   | URL                            | Description          | Status |
|----------|--------------------------------|----------------------|--------|
| `GET`    | `/api/v1/products`             | Get all products     | 200    |
| `GET`    | `/api/v1/products/{id}`        | Get product by ID    | 200/404|
| `POST`   | `/api/v1/products`             | Create a product     | 201    |
| `PUT`    | `/api/v1/products/{id}`        | Update a product     | 200/404|
| `DELETE` | `/api/v1/products/{id}`        | Delete a product     | 204/404|
| `GET`    | `/api/v1/products/{id}/items`  | Get items by product | 200/404|

### Item Endpoints

| Method   | URL                                   | Description          | Status |
|----------|---------------------------------------|----------------------|--------|
| `POST`   | `/api/v1/products/{productId}/items`  | Add item to product  | 201    |
| `GET`    | `/api/v1/items`                       | Get all items        | 200    |
| `GET`    | `/api/v1/items/{id}`                  | Get item by ID       | 200/404|
| `PUT`    | `/api/v1/items/{id}`                  | Update item quantity  | 200/404|
| `DELETE` | `/api/v1/items/{id}`                  | Delete item          | 204/404|

---

## 📋 Sample Postman Requests

### Create a Product
```json
POST /api/v1/products
{
  "productName": "Fresh Milk",
  "createdBy": "admin"
}
```

### Add Item to Product
```json
POST /api/v1/products/1/items
{
  "quantity": 50
}
```

### Update Product
```json
PUT /api/v1/products/1
{
  "productName": "Skimmed Milk",
  "modifiedBy": "admin"
}
```

---

## ⚠️ Error Responses

All errors return a consistent JSON structure:

```json
{
  "statusCode": 404,
  "message": "Product not found with id : '99'",
  "timestamp": "2026-02-20T21:00:00"
}
```

| Status | Meaning              |
|--------|----------------------|
| 400    | Bad Request          |
| 404    | Resource Not Found   |
| 500    | Internal Server Error|
