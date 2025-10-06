# Learn Spring

A simple Spring Boot learning project to explore Spring framework fundamentals.

## Project Structure

- **Controllers**: REST API endpoints
  - `MainController` - Basic controller
  - `UserController` - User management endpoints
- **Models**: Data models
  - `User` - User entity
- **Application**: Main Spring Boot application class

## Getting Started

### Prerequisites
- Java 11 or higher
- Maven

### Running the Application

```bash
./mvnw spring-boot:run
```

Or on Windows:
```cmd
mvnw.cmd spring-boot:run
```

### Building the Project

```bash
./mvnw clean package
```

## API Endpoints

The application provides REST endpoints through the controllers in the `controllers` package.

## Development

This is a learning project for exploring Spring Boot features including:
- REST Controllers
- Model classes
- Spring Boot auto-configuration
- Maven build system

## Resources

- [Spring Boot Documentation](https://spring.io/projects/spring-boot)
- [Spring Framework Reference](https://docs.spring.io/spring-framework/docs/current/reference/html/)
