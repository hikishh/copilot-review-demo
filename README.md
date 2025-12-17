# Copilot Review Demo - Spring Boot REST API

A simple Spring Boot REST API application demonstrating PR review features with intentional code issues including:
- NullPointerException (NPE) vulnerabilities
- Missing dependency injection
- NoSQL injection vulnerabilities
- Missing input validation
- Exposing sensitive data
- Missing authentication/authorization

## Technologies

- Java 17
- Spring Boot 3.2.0
- MongoDB
- Testcontainers for integration testing

## Running the Application

### Prerequisites
- Java 17 or higher
- Maven 3.6+
- Docker (for tests with Testcontainers)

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

- `GET /api/users` - Get all users (⚠️ exposes passwords)
- `GET /api/users/{id}` - Get user by ID (⚠️ NPE if user not found or profile is null)
- `GET /api/users/search?username={username}` - Search users (⚠️ NoSQL injection vulnerability)
- `POST /api/users` - Create a new user (⚠️ no input validation)
- `DELETE /api/users/{id}` - Delete a user (⚠️ no authentication)

### Products API

- `GET /api/products` - Get all products
- `GET /api/products/{id}` - Get product by ID (⚠️ returns null if not found)
- `POST /api/products` - Create a new product (⚠️ no validation for negative prices)

## Running Tests

The project includes integration tests using Testcontainers with MongoDB:

```bash
# Run all tests
mvn test
```

## Intentional Code Issues

This project contains intentional code issues for demonstration purposes:

1. **Missing Dependency Injection** - `UserService` has no constructor or @Autowired annotation
2. **NullPointerException** - `UserController.getUserById()` doesn't check for null user or profile
3. **NoSQL Injection** - `UserRepository.findByUsernameUnsafe()` vulnerable to injection
4. **No Input Validation** - Endpoints accept any input without validation
5. **Exposing Sensitive Data** - Password fields returned in API responses
6. **No Authentication** - Delete operations have no security checks
7. **Poor Error Handling** - Missing proper error responses for not found cases

⚠️ **Do not use this code in production!** These issues are intentional for demonstration purposes.