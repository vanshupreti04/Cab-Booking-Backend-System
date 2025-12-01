# 🚖 Cab Booking Backend System

![Java](https://img.shields.io/badge/Java-17-informational?style=flat&logo=java&logoColor=white)
![Spring Boot](https://img.shields.io/badge/SpringBoot-2.7-green?style=flat&logo=spring&logoColor=white)
![MySQL](https://img.shields.io/badge/MySQL-8-blue?style=flat&logo=mysql&logoColor=white)
![Maven](https://img.shields.io/badge/Maven-3.9-blue?style=flat&logo=apachemaven&logoColor=white)
![API](https://img.shields.io/badge/REST_API-JSON-yellow?style=flat)

A **fully functional backend system** for a cab booking application built with **Spring Boot**, **REST APIs**, **JWT-based authentication**, and **MySQL**. Handles **users, drivers, bookings, and authentication** with proper **error handling**.

---

## ✨ Features

- 🔑 **Authentication**
  - JWT token-based login and registration
  - Secured endpoints with JWT validation
- 👤 **User Management**
  - CRUD operations
  - Profile update & retrieval
- 🚚 **Driver Management**
  - Registration & availability
  - Assign bookings automatically
- 📝 **Booking System**
  - Create, update, cancel, and view bookings
  - Prevent booking conflicts
- 🌐 **RESTful API**
  - JSON-based requests & responses
  - Proper HTTP status codes

---

## 🛠️ Tools & Technologies

| Layer / Feature       | Technology / Tool           |
|-----------------------|----------------------------|
| Backend Framework     | Spring Boot               |
| Security              | Spring Security + JWT      |
| Database              | MySQL                     |
| ORM                   | Spring Data JPA           |
| Build Tool            | Maven                     |
| Java Version          | 17+                        |
| API Testing           | Postman         |

---

## 📁 Project Structure

```text
cab-booking-backend/
│
├── src/main/java/com/cabbooking/
│   ├── controller/       # REST API controllers
│   ├── model/            # Entity classes
│   ├── repository/       # JPA Repositories
│   ├── security/         # JWT & Security Configs
│   ├── service/          # Business logic
│   └── CabBookingApplication.java
│
├── src/main/resources/
│   ├── application.properties  # DB & JWT config
│   
│
├── pom.xml
└── README.md
```
## ⚙️ Getting Started

Follow these steps to **setup and run the backend** on your local machine.

### 1️⃣ Clone the repository

```bash
git clone https://github.com/your-username/cab-booking-backend.git
cd cab-booking-backend
```
### 2️⃣ Setup MySQL Database

1. Open MySQL and create a new database:

```sql
CREATE DATABASE cab_booking_db;
```
2. Update `src/main/resources/application.properties` with your database credentials:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/cab_booking_db
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD
spring.jpa.hibernate.ddl-auto=update

# JWT Config
jwt.secret=YOUR_SECRET_KEY
jwt.expiration=3600000
```
### 3️⃣ Run the Application

Run the Spring Boot application using Maven:

```bash
mvn spring-boot:run
```

- Backend will be available at: `http://localhost:8080`

---

## 📌 API Endpoints Overview

### 🔑 Authentication

| Endpoint                 | Method | Description               |
|---------------------------|--------|---------------------------|
| `/api/auth/user/signup`      | POST   | Register new user         |
| `/api/auth/driver/signup`      | POST   | Register new driver        |
| `/api/auth/signin`      | POST   | Login the user and driver        |

### 👤 User Management

| Endpoint                 | Method | Description               |
|---------------------------|--------|---------------------------|
| `/api/users/{userId}`         | GET    | Get user by ID            |
| `/api/users/rides/completed`         | GET  | Get the completed Rides by User       |
| `/api/users/profile`         | GET | Get the profile of user             |

### 🚚 Driver Management

| Endpoint                 | Method | Description               |
|---------------------------|--------|---------------------------|
| `/api/drivers/profile`            | GET    | Get details of Driver          |
| `/api/drivers/{driverId}/current_ride`       | GET    | Get Driver's current ride          |

### 📝 Ride Management

| Endpoint                 | Method | Description               |
|---------------------------|--------|---------------------------|
| `/api/rides`           | POST    | Request Ride         |
| `/api/rides/{rideId}/accept`      | PUT    | Accept Ride Request |
| `/api/rides/{rideId}/decline`           | PUT   | Cancel Ride Request |
| `/api/rides/{rideId}`      | GET    | Info about the Ride  |

---

## 🚨 Error Handling

All APIs return meaningful HTTP status codes:

```text
200 OK           -> Successful request
201 Created      -> Resource created
400 Bad Request  -> Validation errors
401 Unauthorized -> Invalid or missing JWT
404 Not Found    -> Resource not found
500 Server Error -> Internal server error
```
## 🔮 Future Preview

<img width="1500" height="720" alt="Screenshot 2025-12-01 162822" src="https://github.com/user-attachments/assets/ebe540ec-04e1-427d-a813-38eeeb6feef0" />

