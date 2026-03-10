# Security System

Spring Boot backend project for authentication, user management and access logging.

---

# Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- H2 / PostgreSQL
- REST API
- Postman

---

# Features

- User authentication with PIN
- Access logging system
- Admin user management
- Block / unblock users
- DTO mapping
- Validation
- Global exception handling
- RESTful API design
- Pagination and sorting
- Filtering and searching

---

# Project Structure

```text
security-system
│
├── src
│   └── main
│       ├── java/com/shahsecurity/securitysystem
│       │   ├── controller
│       │   ├── dto
│       │   │   ├── request
│       │   │   └── response
│       │   ├── exception
│       │   ├── mapper
│       │   ├── model
│       │   ├── repository
│       │   ├── service
│       │   ├── spec
│       │   └── ShahsecuritySystemApplication.java
│       │
│       └── resources
│           ├── static
│           └── application.properties
│
├── mvnw
├── mvnw.cmd
├── pom.xml
├── HELP.md
└── README.md
```
Requirements

Before running the project install:

Java 17

IntelliJ IDEA (recommended)

Postman

Optional:

PostgreSQL

Run Project
Run with IntelliJ

Open file

ShahsecuritySystemApplication.java

Click Run.

Run with Maven
mvn spring-boot:run

Application starts on

http://localhost:8080
Default Admin
username: admin
pin: 9999
API Endpoints
Login
POST /api/login?username=admin&pin=9999
Logout
POST /api/logout
Current User
GET /api/me
Users
Basic endpoint
GET /api/users
Pagination / filtering endpoint
GET /api/v2/users?page=0&size=5&sort=username,asc

Available parameters

page
size
sort
q
role
blocked

Example search

GET /api/v2/users?q=admin

Example filter

GET /api/v2/users?role=ADMIN
Logs
Basic endpoint
GET /api/logs
Pagination endpoint
GET /api/v2/logs?page=0&size=10&sort=timestamp,desc

Available filters

userId
eventType
result
ip
from
to

Example

GET /api/v2/logs?eventType=LOGIN
Admin Actions
Block user
POST /api/admin/block?adminPin=9999&username=ivan
Unblock user
POST /api/admin/unblock?adminPin=9999&username=ivan
Validation

Validation implemented using:

@NotBlank
@Pattern
@Valid

Example rule:

PIN must contain exactly 4 digits.

Error Handling

Global exception handling implemented with:

ApiException
GlobalExceptionHandler

Example error response

{
  "timestamp": "2026-03-11T12:00:00",
  "status": 400,
  "message": "Validation failed",
  "path": "/api/login"
}
Database

Project supports:

H2

Used for local development.

PostgreSQL

Example database creation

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
