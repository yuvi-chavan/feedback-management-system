<p align="center">
  <img src="logo.svg" width="420" />
</p>

<p align="center">
  <img src="https://img.shields.io/badge/Java-17-blue" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3.x-brightgreen" />
  <img src="https://img.shields.io/badge/PostgreSQL-Database-lightblue" />
  <img src="https://img.shields.io/badge/Security-JWT-orange" />
  <img src="https://img.shields.io/badge/Build-Maven-yellow" />
  <img src="https://img.shields.io/badge/Project-Active-success" />
</p>

# 📌 Feedback Management System – Spring Boot + JWT + PostgreSQL

A secure backend application where users can **Add Feedback, Edit Feedback, Delete Feedback, and View All Feedback**, protected with JWT authentication.

Built with **Spring Boot 3**, **PostgreSQL**, **Spring Security**, **JWT**, **JPA**, and follows clean modular architecture.

---

# 📂 Project Structure (Matches Actual Repository)

```
src/main/java/com/yourproject/
│
├── SecurityConfig.java
│
├── controller
│      ├── AuthController.java
│      └── FeedbackController.java
│
├── dto
│      ├── AuthResponse.java
│      ├── FeedbackRequest.java
│      ├── FeedbackResponse.java
│      ├── LoginRequest.java
│      └── RegisterRequest.java
│
├── exception
│      ├── GlobalExceptionHandler.java
│      └── UserNotFound.java
│
├── model
│      ├── Feedback.java
│      └── User.java
│
├── repository
│      ├── FeedbackRepository.java
│      └── UserRepository.java
│
├── service
│      ├── FeedbackService.java
│      └── UserService.java
│
├── util
│      ├── CustomUserDetailsService.java
│      ├── JwtAuthFilter.java
│      └── JwtUtil.java
│
└── validator
        ├── UniqueEmail.java
        └── UniqueEmailValidator.java
```

---

# 🚀 Features

- 🔐 User Registration & Login (JWT Authentication)
- 🧑‍💬 Add Feedback  
- ✏️ Update Feedback  
- 🗑 Delete Feedback  
- 📜 Get All Feedback  
- 🧩 DTO + Entity Layer Separation  
- ❗ Centralized Exception Handling  
- ✔ Unique Email Validation Annotation  
- 🧰 Clean layered backend architecture  

---

# 🛠 Tech Stack

- **Java 17**
- **Spring Boot 3**
- **Spring Security + JWT**
- **Spring Data JPA / Hibernate**
- **PostgreSQL**
- **Maven**
- **Lombok**

---

# ⚙️ Setup & Run

### 1️⃣ Clone the Repository
```bash
git clone https://github.com/YOUR_USERNAME/YOUR_REPO.git
cd YOUR_REPO
```

### 2️⃣ Configure PostgreSQL
Update `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/project
spring.datasource.username=postgres
spring.datasource.password=root

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3️⃣ Run the Application
```bash
mvn spring-boot:run
```

Backend starts at:
```
http://localhost:8081
```

---

# 🔐 Authentication APIs

## 📝 Register User  
**POST** `/auth/register`

```json
{
  "name": "User Name",
  "email": "example@gmail.com",
  "password": "password123"
}
```

---

## 🔑 Login  
**POST** `/auth/login`

```json
{
  "email": "example@gmail.com",
  "password": "password123"
}
```

### Response:
```json
{
  "token": "your-jwt-token"
}
```

Use JWT for all protected APIs:
```
Authorization: Bearer <token>
```

---

# 🗂 Feedback APIs (JWT Protected)

## ➕ Add Feedback  
**POST** `/feedback/add`

```json
{
  "message": "The service is very good!"
}
```

---

## 👀 Get All Feedback  
**GET** `/feedback/all`

---

## ✏️ Update Feedback  
**PUT** `/feedback/edit/{id}`

```json
{
  "message": "Updated feedback text"
}
```

---

## 🗑 Delete Feedback  
**DELETE** `/feedback/delete/{id}`

---

# 🗄 ER Diagram

```
+-----------+            +----------------+
|   USER    | 1 ------ * |   FEEDBACK     |
+-----------+            +----------------+
| id (PK)   |            | id (PK)        |
| name      |            | message        |
| email     |            | user_id (FK)   |
| password  |            | created_at     |
+-----------+            +----------------+
```

---

# 📮 Postman Collection

Located at:

```
postman/FeedbackApp.postman_collection.json
```

Import into Postman → Run instantly.

---

# 🧹 .gitignore (Recommended)

```
target/
logs/
.idea/
*.iml
.DS_Store
*.env
```

---

# 👨‍💻 Author

**Your Name** – Yuvraj Chavan 
📧 Email:  yuvichavan968@gmail.com
🔗 LinkedIn:  www.linkedin.com/in/yuvrajchavan21



---

# ⭐ If this project helped you, please give it a star on GitHub!
