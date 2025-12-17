# Copilot Review Demo - Spring Boot REST API

A production-ready Spring Boot REST API application with proper validation, error handling, and security best practices.

## Technologies

- Java 17
- Spring Boot 3.2.0
- MongoDB with Spring Data
- Testcontainers for integration testing
- Jakarta Bean Validation

## Features

- ✅ Proper dependency injection with constructor injection
- ✅ Input validation with Jakarta Bean Validation
- ✅ Secure password handling (write-only, never exposed in responses)
- ✅ Proper error handling with appropriate HTTP status codes
- ✅ Global exception handling with detailed error messages
- ✅ DTO pattern to prevent exposing sensitive data
- ✅ Null-safe operations with Optional
- ✅ RESTful API design with proper status codes (200, 201, 400, 404)

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- MongoDB (or use Docker for tests with Testcontainers)

### Build and Run

```bash
# Build the project
mvn clean install

# Run the application
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

### Users API

- `GET /api/users` - Get all users (passwords excluded from response)
- `GET /api/users/{id}` - Get user by ID (returns 404 if not found)
- `GET /api/users/search?username={username}` - Search users by username
- `POST /api/users` - Create a new user (validates all required fields)
- `DELETE /api/users/{id}` - Delete a user (returns 404 if not found)

### Products API

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID (returns 404 if not found)
- `POST /api/products` - Create a new product (validates price and stock are non-negative)

## Validation Rules

### User Validation
- Username: Required, 3-50 characters
- Email: Required, valid email format
- Password: Required, minimum 6 characters (write-only, never exposed)

### Product Validation
- Name: Required, not blank
- Price: Required, must be positive or zero
- Stock: Required, must be positive or zero

## Running Tests

The project includes integration tests using Testcontainers with MongoDB:

```bash
# Run all tests
mvn test
```

All tests pass successfully with proper validation and error handling.

## Security Features

1. **Constructor Injection** - All services use constructor injection for better testability
2. **Input Validation** - All POST endpoints validate input with `@Valid` annotation
3. **Password Security** - Passwords are write-only and never returned in API responses
4. **Proper Error Handling** - Returns appropriate HTTP status codes (404, 400, etc.)
5. **Null Safety** - All operations check for null values and handle them gracefully
6. **DTO Pattern** - Uses Data Transfer Objects to control what data is exposed