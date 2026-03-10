# Security System

Backend project built with Spring Boot for user authentication, access logging and administration.

---

# Tech Stack

Java 17  
Spring Boot  
Spring Data JPA  
Maven  
H2 / PostgreSQL  
REST API  
Postman  

---

# Project Structure

```text

src
└─ main
├─ java/com/shahsecurity/securitysystem
│ ├─ controller
│ ├─ dto
│ │ ├─ request
│ │ └─ response
│ ├─ exception
│ ├─ mapper
│ ├─ model
│ ├─ repository
│ ├─ service
│ ├─ spec
│ └─ ShahsecuritySystemApplication.java
└─ resources
└─ application.properties
```

---

# Features

DTO mapping  
Validation  
Global exception handling  
RESTful API design  
Pagination and sorting  
Filtering and searching  
User authentication  
Access logging  
Admin block and unblock actions  

---

# Requirements

Before running the project install:

Java 17  
IntelliJ IDEA (recommended)  
Postman  

Optional:

PostgreSQL

---

# Run Project

## Option 1 (IntelliJ IDEA)

Open file


ShahsecuritySystemApplication.java


Click **Run**.

---

## Option 2 (Maven)

Run command:


mvn spring-boot:run


Application will start on


http://localhost:8080


---

# Default Admin


username: admin
pin: 9999


---

# API Endpoints

## Login


POST /api/login?username=admin&pin=9999


---

## Logout


POST /api/logout


---

## Current user


GET /api/me


---

## Users

Old endpoint:


GET /api/users


REST endpoint with pagination / filtering / sorting:


GET /api/v2/users?page=0&size=5&sort=username,asc


Available parameters:


page
size
sort
q
role
blocked


Example search:


GET /api/v2/users?q=admin


Example filter:


GET /api/v2/users?role=ADMIN


---

# Logs

Old endpoint:


GET /api/logs


REST endpoint:


GET /api/v2/logs?page=0&size=10&sort=timestamp,desc


Available filters:


userId
eventType
result
ip
from
to


Example:


GET /api/v2/logs?eventType=LOGIN


---

# Admin Actions

## Block user


POST /api/admin/block?adminPin=9999&username=ivan


---

## Unblock user


POST /api/admin/unblock?adminPin=9999&username=ivan


---

# Validation

DTO validation implemented with:


@NotBlank
@Pattern
@Valid


Example rules:

PIN must contain exactly 4 digits.

---

# Error Handling

Global exception handler:


GlobalExceptionHandler


Example error response:

{
  "timestamp": "2026-03-11T12:00:00",
  "status": 400,
  "message": "Validation failed",
  "path": "/api/login"
}
Database

Project can work with:

H2 database (default)

or

PostgreSQL

Example PostgreSQL database creation:

CREATE DATABASE securitydb;
Postman Testing

Recommended requests:

POST /api/login
GET /api/users
GET /api/logs
GET /api/v2/users?page=0&size=5
GET /api/v2/users?q=admin
GET /api/v2/logs?page=0&size=10
GET /api/v2/logs?eventType=LOGIN
POST /api/admin/block
POST /api/admin/unblock
