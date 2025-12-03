# Rent Read

A Spring Boot application for managing book rentals, users, and authentication.

## Features
- User registration and authentication
- Book management (CRUD)
- Book rental and return

## API Endpoints

### Authentication
- **POST /api/v1/auth/register**
  - Register a new user
  - Request: `{ "firstName": "John", "lastName": "Doe", "email": "john@example.com", "password": "pass", "roles": "USER" }`
  - Response: `{}`

- **POST /api/v1/auth/login**
  - Login user
  - Request: `{ "email": "john@example.com", "password": "pass" }`
  - Response: `{}`

### Book Management
- **POST /api/v1/books/add**
  - Add a new book (Admin only)
  - Request: `{ "title": "Book Title", "author": "Author", "genre": "Fiction", "availabilityStatus": "AVAILABLE" }`
  - Response: `{ "bookId": 1, "message": "Book added successfully" }`

- **GET /api/v1/books**
  - Get all books
  - Response: `[ { "id": 1, "title": "Book Title", "author": "Author", "genre": "Fiction", "availabilityStatus": "AVAILABLE" } ]`

- **GET /api/v1/books/{id}**
  - Get book by ID
  - Response: `{ "id": 1, "title": "Book Title", "author": "Author", "genre": "Fiction", "availabilityStatus": "AVAILABLE" }`

- **PUT /api/v1/books/{id}**
  - Update book (Admin only)
  - Request: `{ "title": "New Title", "author": "New Author", "genre": "Non-Fiction", "availabilityStatus": "UNAVAILABLE" }`
  - Response: `{ "bookId": 1, "message": "Book updated successfully" }`

- **DELETE /api/v1/books/{id}**
  - Delete book (Admin only)
  - Response: `{ "bookId": 1, "message": "Book deleted successfully" }`

### Rental Management
- **POST /api/v1/rent/{bookId}**
  - Rent a book (User only, max 2 active rentals)
  - Response: `{ "message": "Book rented successfully", "bookId": 1, "bookTitle": "Book Title", "userId": 2, "userEmail": "user@example.com" }`

- **POST /api/v1/return/{bookId}**
  - Return a rented book
  - Response: `{ "message": "Book returned successfully", "bookId": 1, "bookTitle": "Book Title", "userId": 2, "userEmail": "user@example.com" }`

## Error Handling
- Returns meaningful error messages for invalid requests, not found resources, and business rule violations.

## Getting Started
1. Clone the repository
2. Configure `application.properties` for your database
3. Build and run the project:
   ```
   ./gradlew bootRun
   ```
4. Access APIs via Postman or any HTTP client

## Technologies Used
- Java 21
- Spring Boot
- Spring Data JPA
- Spring Security
- MySQL
- JUnit & Mockito



