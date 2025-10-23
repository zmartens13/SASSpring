# Library Management System – Spring Boot + H2

A lightweight **Spring Boot** application that manages users and books in a library.  
Users can check out and return books, while the system keeps track of which books are currently checked out by each user.

---

## Features

- Track books and their checkout status  
- Maintain user profiles  
- Associate users with checked-out books  
- Prevent multiple users from checking out the same book  
- RESTful API endpoints  
- In-memory H2 database for easy testing  
- Exception handling (e.g., user not found, book already checked out)  
- DTOs used to prevent circular references and control response structure  

---

## Tech Stack

- **Backend:** Java 17+, Spring Boot
- **Data Access:** Spring Data JPA
- **Database:** H2 (in-memory)
- **Serialization:** Jackson (JSON)
- **Build Tool:** Maven


---

## Setup Instructions

### 1. Build the project
```bash
mvn clean install
```

### 2. Run the Application
```bash
mvn spring-boot:run
```
**The application will start on http://localhost:8080/**

### 3. Access the H2-Console
Go to http://localhost:8080/h2-console

```yaml
JDBC URL: jdbc:h2:mem:testdb
Username: sa
Password: (leave blank)
```
## API Endpoints

### User Endpoints

- **GET `/users/{userID}`** — Retrieve a user’s name and checked-out books
- **GET `/users/books/{userID}`** — Get all books checked out by a user

### Book Endpoints

- **GET `/books/{bookID}`** — Get the availability status of a book
- **POST `/books/{bookID}/{userID}`** — Check out a book to a user
- **POST `/books/{bookID}`** — Return a checked-out book

---

## Exception Handling

- **ResourceNotFoundException** — `404 Not Found` — When a requested book or user does not exist
- **UnavailableCheckoutException** — `409 Conflict` — When a book is already checked out

All exceptions are handled globally via `GlobalExceptionHandler`.

---

## Example JSON Responses

**GET /users/1**
```json
{
    "id": 1,
    "name": "Nash",
    "bookTitles": [
        "The Final Empire"
    ]
}
```

**GET /users/books/1**

```json
[
    {
        "bookID": 1,
        "title": "The Final Empire",
        "author": "Brandon Sanderson",
        "available": false
    }
]
```

**GET /books/1**
```json
{
    "id": 1,
    "title": "The Final Empire",
    "author": "Brandon Sanderson",
    "checkedOutByID": null,
    "available": true
}
```

**POST /books/1/checkout/1**

```json
{
    "id": 1,
    "title": "The Final Empire",
    "author": "Brandon Sanderson",
    "checkedOutByID": null,
    "available": false
}
```

**POST /books/1/return**

```json
{
    "id": 1,
    "title": "The Final Empire",
    "author": "Brandon Sanderson",
    "checkedOutByID": null,
    "available": true
}
```

---