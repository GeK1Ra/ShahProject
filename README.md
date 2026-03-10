# Security System

Backend project built with Spring Boot for user authentication, access control, logging, and administration.

## Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA
- Maven
- H2 / PostgreSQL
- REST API
- Postman

## Features

- DTOs and data mapping
- Validation
- Global exception handling
- RESTful API design
- Pagination and sorting
- Filtering and searching
- User login system
- Access logging
- Admin block / unblock actions

## Project Structure

```text
src
└── main
    ├── java/com/shahsecurity/securitysystem
    │   ├── controller
    │   ├── dto
    │   │   ├── request
    │   │   └── response
    │   ├── exception
    │   ├── mapper
    │   ├── model
    │   ├── repository
    │   ├── service
    │   ├── spec
    │   └── ShahsecuritySystemApplication.java
    └── resources
        ├── static
        └── application.properties
Requirements

Before запуском проекта install:

JDK 17

IntelliJ IDEA Community (recommended)

Postman

PostgreSQL (optional, if using PostgreSQL config)

Run Project
Option 1: run with Maven Wrapper
mvnw.cmd spring-boot:run
Option 2: run from IntelliJ IDEA

Open:

ShahsecuritySystemApplication.java

Then click Run.

Default URL
http://localhost:8080
Default Admin
username: admin
pin: 9999
API Endpoints
Authentication
Login
POST /api/login?username=admin&pin=9999
Logout
POST /api/logout
Current session info
GET /api/me
Users
Old endpoint
GET /api/users
REST endpoint with pagination / sorting / filtering / search
GET /api/v2/users?page=0&size=5&sort=username,asc&q=ad&role=ADMIN&blocked=false

Supported query params:

page

size

sort

q

role

blocked

Logs
Old endpoint
GET /api/logs
REST endpoint with pagination / sorting / filtering
GET /api/v2/logs?page=0&size=10&sort=timestamp,desc&userId=1&eventType=LOGIN&result=SUCCESS&ip=127.0.0.1

Supported query params:

page

size

sort

userId

eventType

result

ip

from

to

Date format example:

2026-03-04T10:00:00
Admin actions
Block user
POST /api/admin/block?adminPin=9999&username=ivan
Unblock user
POST /api/admin/unblock?adminPin=9999&username=ivan
Validation

Request DTO validation is implemented with:

@NotBlank

@Pattern

@Valid

Example:

login pin must be exactly 4 digits

admin pin must be exactly 4 digits

Error Handling

Global exception handling is implemented with:

ApiException

GlobalExceptionHandler

Error response format:

{
  "timestamp": "2026-03-11T12:00:00",
  "status": 400,
  "message": "Validation failed",
  "path": "/api/auth/login",
  "details": {
    "pin": "pin must be exactly 4 digits"
  }
}
Database

The project can work with:

H2

For simple local запуск and testing.

PostgreSQL

For full database usage.

If PostgreSQL is used, create database:

CREATE DATABASE securitydb;
Postman Testing

Recommended Postman requests:

POST /api/login

GET /api/users

GET /api/logs

GET /api/v2/users?page=0&size=5

GET /api/v2/users?role=ADMIN

GET /api/v2/users?q=ad

GET /api/v2/logs?page=0&size=10

GET /api/v2/logs?eventType=LOGIN
