# SOIMS – Secure Order Inventory Management System

- RESTful API for managing users, products, inventory, and orders with JWT-based security.

## Requirements

- CRUD operations for users, products, inventory, and orders

- Role-based access control (ADMIN / MANAGER / USER)

- JWT authentication and authorization

- Stock management during order placement

- Inventory updates on purchase
  
# Getting Started

## Clone the project

git clone https://github.com/AleTejaswini/SOIMS.git

## Open in IDE

- Import as Maven Project

- Run mvn clean install

## Run Application

- Run as Spring Boot Application

- Default port:

  8080

## Prerequisites

- Java 17+

- Spring Boot 3+

- Maven

- MySQL Database

- Postman / Swagger for API testing

## Maven Dependencies

- spring-boot-starter-web

- spring-boot-starter-data-jpa

- spring-boot-starter-security

- spring-boot-starter-validation

- mysql-connector-j

- liquibase-core

- mapstruct

- jjwt (JWT authentication)

- springdoc-openapi (Swagger UI)

## Security

- JWT-based authentication

- Role-based authorization:

- ADMIN → products, inventory management

- USER → orders, view products

## Swagger

API documentation available at:

http://localhost:8080/swagger-ui/index.html

## Database

- MySQL used for persistence

- Liquibase manages schema changes automatically

# Main Features

## User Management

- Register user

- Login (JWT token generation)

- Role assignment

## Product Management

- Add product (ADMIN only)

- View products

- Update and delete products

## Inventory Management

- Add stock

- Reduce stock

- Track available quantity

## Order Management

- Place order

- Auto stock deduction

- Order-item mapping

## Testing APIs

- Use Swagger UI or Postman:

1. Register user
2. Login to get JWT token
3. Add token in Authorization header:

Bearer:  your-token

4. Access protected APIs

## Developer

## Ale Tejaswini

