# spring-webflux-mongodb

This is a **reactive** Spring Boot application that demonstrates how to build a **non-blocking CRUD API** using **Spring WebFlux** and **MongoDB** for a simple `Product` entity.

## 📦 Tech Stack

- **Spring Boot** (v2.7)
- **Spring WebFlux**
- **MongoDB** (Reactive)
- **Lombok** (for boilerplate reduction)
- **Maven**

## 📁 Project Structure

```
src/
 └── main/
     ├── java/com/example/productapp/
     │   ├── controller/
     │   │   └── ProductController.java
     │   ├── dto/
     │   │   └── ProductDTO.java
     │   ├── entity/
     │   │   └── Product.java
     │   ├── repository/
     │   │   └── ProductRepository.java
     │   ├── service/
     │   │   └── ProductService.java
     │   ├── utils/
     │   │   └── AppUtils.java
     │   └── ProductAppApplication.java
     └── resources/
         └── application.properties
```

## 🚀 How to Run

### Prerequisites:
- Java 11
- MongoDB (running locally or via Docker)
- Maven

### Clone the repository

```bash
git clone https://github.com/hajala76/spring-webflux-mongodb.git
cd springboot-mongodb-reactive-crud
```

### Run with Maven

```bash
./mvnw spring-boot:run
```

MongoDB should be running on `mongodb://localhost:27017` (you can change this in `application.properties`).
