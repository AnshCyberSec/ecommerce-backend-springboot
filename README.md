# 🛒 E-Commerce Backend API (Spring Boot)

A **production-level backend REST API** for an e-commerce application built using **Spring Boot**.
This project follows **clean layered architecture**, proper **DTO mapping**, **pagination**, **sorting**, **search**, and **global exception handling** — suitable for **real-world applications and interviews**.

---

## 🚀 Features

### ✅ Category Module

* Create category
* Get all categories (pagination)
* Get category by ID
* Update category
* Delete category

### ✅ Product Module

* Create product (linked with category)
* Get all products (pagination + sorting)
* Get products by category
* Search products by name (case-insensitive)
* Update product (safe production-level update)
* Delete product (validated delete)

### ✅ Common / Backend Quality

* Clean DTO–Mapper–Service–Repository separation
* Database-level pagination & sorting (no manual sorting)
* Global exception handling with proper HTTP status codes
* Reusable `ResourceNotFoundException`
* Production-style API responses

---

## 🧱 Tech Stack

* **Java 17**
* **Spring Boot**
* **Spring Data JPA**
* **Hibernate**
* **MySQL / H2 (configurable)**
* **Lombok**
* **Maven**

---

## 📁 Project Structure

```
com.ecom.product
│
├── controller        # REST Controllers
├── service           # Service interfaces
├── service.impl      # Business logic
├── repository        # JPA repositories
├── model             # JPA entities
├── dto
│   ├── request       # Request DTOs
│   └── response      # Response DTOs
├── mapper            # Entity ↔ DTO mappers
├── exception         # Global exception handling
└── config            # Configuration (if any)
```

---

## 🔗 API Endpoints

### 📌 Category APIs

| Method | Endpoint               | Description                     |
| ------ | ---------------------- | ------------------------------- |
| POST   | `/api/categories`      | Create category                 |
| GET    | `/api/categories`      | Get all categories (pagination) |
| GET    | `/api/categories/{id}` | Get category by ID              |
| PUT    | `/api/categories/{id}` | Update category                 |
| DELETE | `/api/categories/{id}` | Delete category                 |

---

### 📌 Product APIs

| Method | Endpoint                              | Description                             |
| ------ | ------------------------------------- | --------------------------------------- |
| POST   | `/api/products`                       | Create product                          |
| GET    | `/api/products`                       | Get all products (pagination + sorting) |
| GET    | `/api/products/{id}`                  | Get product by ID                       |
| GET    | `/api/products/category/{categoryId}` | Products by category                    |
| GET    | `/api/products/search?keyword=`       | Search products by name                 |
| PUT    | `/api/products/{id}`                  | Update product                          |
| DELETE | `/api/products/{id}`                  | Delete product                          |

---

## 🔄 Pagination & Sorting Example

```
GET /api/products?page=0&size=5&sortBy=price&direction=desc
```

---

## 🔍 Search Example

```
GET /api/products/search?keyword=book&page=0&size=5
```

---

## ⚠️ Error Handling Example

```json
{
  "timestamp": "2026-01-22T10:15:30",
  "status": 404,
  "error": "Not Found",
  "message": "Product not found with id: 99"
}
```

---

## 🛠️ How to Run

1. Clone the repository

```bash
git clone https://github.com/<your-username>/ecommerce-backend-springboot.git
```

2. Navigate to project

```bash
cd ecommerce-backend-springboot
```

3. Run application

```bash
mvn spring-boot:run
```

4. API will be available at

```
http://localhost:8080
```

---

## 🎯 Why This Project?

* Demonstrates **real-world backend architecture**
* Covers **most asked Spring Boot interview topics**
* Clean, readable, and scalable codebase
* Suitable for **freshers & junior backend developers**

---

## 📌 Future Enhancements

* Validation using `@Valid`
* Authentication & Authorization (JWT)
* Swagger / OpenAPI documentation
* Unit & integration testing

---

## 👨‍💻 Author

**Anshuman Dalabehera**
Backend Developer | Java | Spring Boot

---

⭐ If you like this project, don’t forget to star the repository!
