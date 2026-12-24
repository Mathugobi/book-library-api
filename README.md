# Book Library API

A REST API for managing books, built with Spring Boot. It supports full CRUD, input validation, pagination, sorting and search.

## Tech stack
- Java 17+
- Spring Boot, Spring Web, Spring Data JPA
- PostgreSQL
- Maven
- Lombok, ModelMapper

## Features
- Create, read, update and delete books
- Request and response DTOs (the database entity is never exposed)
- Validation with clear `400` error messages
- Global exception handling (`404` for a missing book)
- Pagination, sorting and search by title

## Endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/books` | Add a book |
| GET | `/books` | List books (paged) |
| GET | `/books/{id}` | Get one book |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |

Query parameters for `GET /books`: `title`, `page` (starts at 0), `size` (max 50), `sortBy` (`id`, `title`, `price`), `dir` (`asc` or `desc`).

Example: `GET /books?title=fire&sortBy=price&dir=desc&page=0&size=5`

## Run it locally
1. Install PostgreSQL and create a database: `CREATE DATABASE booklibrary;`
2. Copy `src/main/resources/example.properties` to `src/main/resources/application.properties` and put your own database password in it.
3. Run `mvn spring-boot:run`
4. The API starts at `http://localhost:8080`

## Sample request
```json
POST /books
{
  "title": "Wings of Fire",
  "author": "A. P. J. Abdul Kalam",
  "price": 350.0
}
```

## Author
Mathu Gobi