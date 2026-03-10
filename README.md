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
