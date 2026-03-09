# Phase 2: Spring Boot Backend

## Overview
RESTful API backend service for the Subscription Management System built with Spring Boot, Spring Data JPA, and MySQL database.

## Features
- ✅ RESTful API endpoints for all CRUD operations
- ✅ MySQL database persistence with JPA/Hibernate
- ✅ MVC architecture (Controller, Service, Repository layers)
- ✅ Comprehensive validation (server-side)
- ✅ Global exception handling
- ✅ Search by subscriber name (case-insensitive)
- ✅ Filter by subscription status
- ✅ CORS enabled for frontend integration
- ✅ Proper HTTP status codes

## Technology Stack
- Spring Boot 3.2.0
- Spring Web (REST APIs)
- Spring Data JPA (ORM)
- MySQL 8.0+
- Hibernate (JPA implementation)
- Maven (dependency management)
- Java 17

## Project Structure
```
phase2-backend/
├── src/
│   ├── main/
│   │   ├── java/com/subscription/
│   │   │   ├── SubscriptionApplication.java      # Main class
│   │   │   ├── controller/
│   │   │   │   └── SubscriptionController.java   # REST endpoints
│   │   │   ├── service/
│   │   │   │   └── SubscriptionService.java      # Business logic
│   │   │   ├── repository/
│   │   │   │   └── SubscriptionRepository.java   # Data access
│   │   │   ├── model/
│   │   │   │   └── Subscription.java             # JPA entity
│   │   │   ├── exception/
│   │   │   │   ├── ResourceNotFoundException.java
│   │   │   │   ├── ValidationException.java
│   │   │   │   └── GlobalExceptionHandler.java
│   │   │   └── dto/
│   │   │       └── ErrorResponse.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Prerequisites
- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+

## Database Setup

### 1. Install MySQL
Download and install MySQL from [https://dev.mysql.com/downloads/](https://dev.mysql.com/downloads/)

### 2. Create Database
The application will automatically create the database if it doesn't exist. Default configuration:
- Database: `subscription_db`
- Username: `root`
- Password: `root`

To use different credentials, update `application.properties`:
```properties
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### 3. Database Schema
The application uses Hibernate's `ddl-auto=update` to automatically create/update tables:

```sql
CREATE TABLE subscriptions (
    subscription_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    subscriber_name VARCHAR(255) NOT NULL,
    email VARCHAR(255) NOT NULL,
    plan_type VARCHAR(50) NOT NULL,
    subscription_start_date DATE NOT NULL,
    subscription_end_date DATE NOT NULL,
    subscription_status VARCHAR(50) NOT NULL,
    created_date_time DATETIME NOT NULL
);
```

## How to Run

### Using Maven
```bash
cd phase2-backend
mvn clean install
mvn spring-boot:run
```

### Using JAR
```bash
cd phase2-backend
mvn clean package
java -jar target/subscription-backend-1.0.0.jar
```

The server will start on `http://localhost:8080`

## API Endpoints

### Base URL
```
http://localhost:8080/api/subscriptions
```

### Endpoints

| Method | Endpoint | Description | Request Body | Response |
|--------|----------|-------------|--------------|----------|
| POST | `/api/subscriptions` | Create subscription | Subscription JSON | 201 Created |
| GET | `/api/subscriptions` | Get all subscriptions | None | 200 OK |
| GET | `/api/subscriptions/{id}` | Get by ID | None | 200 OK |
| PUT | `/api/subscriptions/{id}` | Update subscription | Subscription JSON | 200 OK |
| DELETE | `/api/subscriptions/{id}` | Delete subscription | None | 200 OK |
| GET | `/api/subscriptions/search?name={name}` | Search by name | None | 200 OK |
| GET | `/api/subscriptions/filter?status={status}` | Filter by status | None | 200 OK |

### Request/Response Examples

#### Create Subscription
**Request:**
```bash
POST http://localhost:8080/api/subscriptions
Content-Type: application/json

{
  "subscriberName": "John Doe",
  "email": "john.doe@example.com",
  "planType": "Premium",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active"
}
```

**Response (201 Created):**
```json
{
  "subscriptionId": 1,
  "subscriberName": "John Doe",
  "email": "john.doe@example.com",
  "planType": "Premium",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active",
  "createdDateTime": "2024-01-15T10:30:00"
}
```

#### Get All Subscriptions
**Request:**
```bash
GET http://localhost:8080/api/subscriptions
```

**Response (200 OK):**
```json
[
  {
    "subscriptionId": 1,
    "subscriberName": "John Doe",
    "email": "john.doe@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-01-01",
    "subscriptionEndDate": "2024-12-31",
    "subscriptionStatus": "Active",
    "createdDateTime": "2024-01-15T10:30:00"
  }
]
```

#### Search by Name
**Request:**
```bash
GET http://localhost:8080/api/subscriptions/search?name=john
```

#### Filter by Status
**Request:**
```bash
GET http://localhost:8080/api/subscriptions/filter?status=Active
```

#### Update Subscription
**Request:**
```bash
PUT http://localhost:8080/api/subscriptions/1
Content-Type: application/json

{
  "subscriberName": "John Doe",
  "email": "john.updated@example.com",
  "planType": "Standard",
  "subscriptionStartDate": "2024-01-01",
  "subscriptionEndDate": "2024-12-31",
  "subscriptionStatus": "Active"
}
```

#### Delete Subscription
**Request:**
```bash
DELETE http://localhost:8080/api/subscriptions/1
```

**Response (200 OK):**
```
(Empty body)
```

### Error Responses

#### Validation Error (400 Bad Request)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 400,
  "error": "Validation Failed",
  "message": "Validation failed",
  "path": "/api/subscriptions",
  "validationErrors": [
    "Subscriber name cannot be empty",
    "Email format is invalid"
  ]
}
```

#### Not Found (404 Not Found)
```json
{
  "timestamp": "2024-01-15T10:30:00",
  "status": 404,
  "error": "Not Found",
  "message": "Subscription not found with ID: 999",
  "path": "/api/subscriptions/999",
  "validationErrors": []
}
```

## Validation Rules

### Mandatory Fields
- Subscriber Name (not empty)
- Email (not empty, valid format)
- Plan Type (not empty, must be: Basic, Standard, or Premium)
- Start Date (not null)
- End Date (not null)
- Status (not empty, must be: Active, Expired, or Cancelled)

### Email Format
Must match pattern: `^[^\s@]+@[^\s@]+\.[^\s@]+$`

### Plan Types
- Basic
- Standard
- Premium

### Statuses
- Active
- Expired
- Cancelled

## Testing with cURL

### Create
```bash
curl -X POST http://localhost:8080/api/subscriptions \
  -H "Content-Type: application/json" \
  -d '{
    "subscriberName": "Jane Smith",
    "email": "jane@example.com",
    "planType": "Standard",
    "subscriptionStartDate": "2024-02-01",
    "subscriptionEndDate": "2024-08-01",
    "subscriptionStatus": "Active"
  }'
```

### Get All
```bash
curl http://localhost:8080/api/subscriptions
```

### Get by ID
```bash
curl http://localhost:8080/api/subscriptions/1
```

### Update
```bash
curl -X PUT http://localhost:8080/api/subscriptions/1 \
  -H "Content-Type: application/json" \
  -d '{
    "subscriberName": "Jane Smith Updated",
    "email": "jane.updated@example.com",
    "planType": "Premium",
    "subscriptionStartDate": "2024-02-01",
    "subscriptionEndDate": "2024-08-01",
    "subscriptionStatus": "Active"
  }'
```

### Delete
```bash
curl -X DELETE http://localhost:8080/api/subscriptions/1
```

### Search
```bash
curl "http://localhost:8080/api/subscriptions/search?name=jane"
```

### Filter
```bash
curl "http://localhost:8080/api/subscriptions/filter?status=Active"
```

## Configuration

### Change Port
Edit `application.properties`:
```properties
server.port=9090
```

### Database Configuration
Edit `application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/your_database
spring.datasource.username=your_username
spring.datasource.password=your_password
```

### Logging
Adjust logging levels in `application.properties`:
```properties
logging.level.com.subscription=DEBUG
logging.level.org.hibernate.SQL=DEBUG
```

## Architecture

### MVC Pattern
- **Controller Layer**: Handles HTTP requests/responses
- **Service Layer**: Contains business logic and validation
- **Repository Layer**: Manages database operations
- **Model Layer**: Defines JPA entities

### Exception Handling
- Global exception handler using `@RestControllerAdvice`
- Custom exceptions: `ResourceNotFoundException`, `ValidationException`
- Structured error responses with validation details

## Next Steps
Proceed to **Phase 3** for the modern, animated frontend with HTML/CSS/JavaScript.
