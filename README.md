# CRUD Operations using Redis Caching (Spring Boot)

This project demonstrates how to implement CRUD (Create, Read, Update, Delete) operations using **Spring Boot** with **Redis caching** to improve application performance and reduce database load.

## 🚀 Features

* RESTful API built with Spring Boot
* Redis caching integration
* CRUD operations (Create, Read, Update, Delete)
* Cache optimization for faster data retrieval
* Cache invalidation on update and delete
* Layered architecture (Controller → Service → Repository)
* Exception handling and validation

## 🛠️ Tech Stack

* Java
* Spring Boot
* Spring Data Redis
* MySQL / PostgreSQL
* Maven
* REST API
* Redis

## 📌 API Endpoints

| Method | Endpoint        | Description           |
| ------ | --------------- | --------------------- |
| POST   | /customers      | Create a new customer |
| GET    | /customers/{id} | Get customer by ID    |
| PUT    | /customers/{id} | Update customer       |
| DELETE | /customers/{id} | Delete customer       |

## ⚡ How Redis Caching Works

1. Client sends request
2. Application checks Redis cache
3. If data exists → return from cache
4. If not → fetch from database
5. Store result in Redis
6. Return response

## ▶️ Run the Project

```bash
mvn spring-boot:run
```

## 👨‍💻 Author
TAPAN MANNA
