# Spring 6 REST MVC

A Spring Boot REST API application for managing beer inventory and orders, converted from Java to Kotlin.

## Features

- Beer inventory management
- Customer management
- Order processing
- JPA/Hibernate data persistence
- RESTful API endpoints
- Spring Security with OAuth2
- Kafka integration for event-driven architecture
- Docker support

## Technology Stack

- **Language**: Kotlin
- **Framework**: Spring Boot 6
- **Database**: H2 (in-memory for development)
- **Build Tool**: Maven
- **Security**: Spring Security with OAuth2 Resource Server
- **Messaging**: Apache Kafka
- **Containerization**: Docker

## Getting Started

### Prerequisites

- Java 21 or higher
- Maven 3.6 or higher
- Docker (optional)

### Running the Application

1. Clone the repository
2. Navigate to the project directory
3. Run the application:
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start on `http://localhost:8080`

### API Endpoints

- **Beers**: `/api/v1/beer`
- **Customers**: `/api/v1/customer`
- **Orders**: `/api/v1/beer-order`

### Docker

Build and run with Docker:

```bash
docker build -t spring6-rest-mvc .
docker run -p 8080:8080 spring6-rest-mvc
```

Or use Docker Compose:

```bash
docker-compose up
```

## Project Structure

```
src/main/kotlin/guru/springframework/spring6restmvc/
├── config/          # Configuration classes
├── controller/      # REST controllers
├── dto/            # Data transfer objects
├── entities/       # JPA entities
├── repositories/   # Data repositories
└── services/       # Business logic services
```

## Development

The application uses:
- Kotlin data classes for DTOs and entities
- Constructor injection for dependency management
- JPA repositories for data access
- Spring Security for authentication
- Kafka for asynchronous messaging

## License

This project is for educational purposes.
