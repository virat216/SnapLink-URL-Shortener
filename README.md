# 🔗 SnapLink

A secure and scalable **URL Shortener Backend** built using **Java**, **Spring Boot**, **Spring Security**, **Spring Data JPA**, **JWT**, and **MySQL** following enterprise-level architecture and best practices.

---

## 🚀 Project Overview

SnapLink is a RESTful backend application that allows authenticated users to create, manage, and track shortened URLs securely.

The application provides JWT-based authentication, unique short-code generation, public URL redirection, click analytics, and complete URL management APIs while following clean architecture and SOLID principles.

---

## ✨ Features

### 🔐 Authentication & Security

- User Registration
- User Login
- JWT Authentication
- BCrypt Password Encryption
- Stateless Authentication
- Spring Security Integration

### 🔗 URL Management

- Create Short URLs
- Redirect using Short Code
- View All User URLs
- View URL Details
- Update URL
- Delete URL

### 📊 Analytics

- Click Count Tracking
- Last Accessed Timestamp
- Created Timestamp
- Active/Inactive URL Status

### ⚙️ Backend Features

- RESTful APIs
- DTO Pattern
- MapStruct Object Mapping
- Bean Validation
- Global Exception Handling
- JPA Auditing
- Layered Architecture
- Secure Random Short Code Generation
- Configurable Base URL

---

## 🏗️ Tech Stack

| Category | Technology |
|----------|------------|
| Language | Java 21 |
| Framework | Spring Boot |
| Security | Spring Security, JWT |
| Database | MySQL |
| ORM | Spring Data JPA (Hibernate) |
| Build Tool | Maven |
| Object Mapping | MapStruct |
| Validation | Jakarta Bean Validation |
| Boilerplate Reduction | Lombok |
| Version Control | Git & GitHub |

---

## 📁 Project Structure

```text
src
└── main
    └── java
        └── com.virat.snaplink
            ├── common
            ├── config
            ├── controller
            ├── dto
            │   ├── auth
            │   └── url
            ├── entity
            ├── enums
            ├── exception
            ├── mapper
            ├── repository
            ├── security
            │   ├── config
            │   ├── jwt
            │   └── service
            ├── service
            │   └── impl
            ├── util
            └── SnapLinkApplication
```

---

## 📌 REST APIs

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/auth/register` | Register User |
| POST | `/api/v1/auth/login` | Login User |

### URL Management

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/v1/urls` | Create Short URL |
| GET | `/api/v1/urls` | Get User URLs |
| GET | `/api/v1/urls/{id}` | Get URL Details |
| PUT | `/api/v1/urls/{id}` | Update URL |
| DELETE | `/api/v1/urls/{id}` | Delete URL |
| GET | `/api/v1/urls/{id}/analytics` | URL Analytics |

### Public Endpoint

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/{shortCode}` | Redirect to Original URL |

---

## 🗄️ Database Design

### User

- id
- name
- email
- password
- role
- createdAt
- updatedAt

### ShortUrl

- id
- originalUrl
- shortCode
- title
- clickCount
- active
- expiresAt
- lastAccessedAt
- createdAt
- updatedAt
- user_id

Relationship:

```
User (1) -------- (Many) ShortUrl
```

---

## 🔒 Authentication Flow

```
Register
      ↓
Login
      ↓
JWT Token
      ↓
Authorization Header
      ↓
Protected APIs
```

---

## ▶️ Running the Project

### Clone Repository

```bash
git clone https://github.com/virat216/SnapLink.git
```

### Navigate

```bash
cd SnapLink
```

### Configure Database

Update `application.properties`

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/snaplink
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD

jwt.secret=YOUR_SECRET
app.base-url=http://localhost:8080
```

### Run

```bash
mvn spring-boot:run
```

Application starts at:

```
http://localhost:8080
```

---

## 📈 Current Progress

### ✅ Completed

- Authentication Module
- JWT Security
- URL Creation
- URL Redirection
- URL Management
- Click Analytics
- Exception Handling
- Bean Validation
- Layered Architecture

### 🚧 Planned Features

- Pagination
- Search & Sorting
- Custom URL Alias
- URL Expiration
- Swagger/OpenAPI
- Docker
- Unit Testing
- Integration Testing
- Cloud Deployment

---

## 📷 Screenshots

Coming Soon

- Postman Collection
- API Responses
- Database Schema
- Swagger Documentation

---

## 👨‍💻 Author

**Virat Jaiswal**

GitHub: https://github.com/virat216

LinkedIn: https://www.linkedin.com/in/viratjaiswal216/

---

## ⭐ Support

If you found this project useful, consider giving it a ⭐ on GitHub.