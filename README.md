# FinTrack - Personal Expense & Budget Management System

A backend-driven personal expense and budget management application built with Java Spring Boot and MySQL.

## Features

- User registration and management
- Custom expense categories (Food, Travel, Shopping, etc.)
- Expense tracking with amount, description, date, and category
- Bulk expense import from JSON
- Monthly expense analysis and reporting
- RESTful API architecture

## Tech Stack

- Java 17
- Spring Boot 3.2.0
- Spring Data JPA
- MySQL Database
- Hibernate ORM
- Lombok
- Maven

## Prerequisites

- JDK 17 or higher
- MySQL 8.0 or higher
- Maven 3.6+

## Setup

1. Configure MySQL database in `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/fintrack_db
spring.datasource.username=your_username
spring.datasource.password=your_password
```

2. Build the project:
```bash
mvn clean install
```

3. Run the application:
```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Users
- `POST /api/users` - Create a new user
- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID

### Categories
- `POST /api/categories` - Create a new category
- `GET /api/categories/user/{userId}` - Get categories by user

### Expenses
- `POST /api/expenses` - Create a new expense
- `POST /api/expenses/bulk` - Bulk import expenses
- `GET /api/expenses/user/{userId}` - Get expenses by user
- `GET /api/expenses/analysis?userId={id}&month={m}&year={y}` - Get monthly analysis

## Example Requests

### Create User
```json
POST /api/users
{
  "username": "john_doe",
  "email": "john@example.com"
}
```

### Create Category
```json
POST /api/categories
{
  "name": "Food",
  "description": "Food and dining expenses",
  "userId": 1
}
```

### Create Expense
```json
POST /api/expenses
{
  "amount": 50.00,
  "description": "Lunch at restaurant",
  "date": "2026-03-02",
  "userId": 1,
  "categoryId": 1
}
```

### Bulk Import
```json
POST /api/expenses/bulk
[
  {
    "amount": 30.00,
    "description": "Grocery shopping",
    "date": "2026-03-01",
    "userId": 1,
    "categoryId": 1
  },
  {
    "amount": 100.00,
    "description": "Flight ticket",
    "date": "2026-03-02",
    "userId": 1,
    "categoryId": 2
  }
]
```

## Architecture

The application follows a layered architecture:
- **Controller Layer**: Handles HTTP requests and responses
- **Service Layer**: Contains business logic
- **Repository Layer**: Data access using Spring Data JPA
- **Entity Layer**: JPA entities with relationships
- **DTO Layer**: Data transfer objects for API communication
