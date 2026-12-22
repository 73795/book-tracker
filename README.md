# Book Tracker

Student ID: **73795**
Partner's student ID: **73686**

## Description

Book Tracker is a web application for managing a personal book list. Users can add, edit, delete and search books, set a reading status and a rating, and add authors. The application also shows movies from the partner's Movie Tracker through its REST API.

Built with Java 21, Micronaut, PostgreSQL and Flyway. It is based on my previous assignment, extended with partner API integration.

## Links

- My application: https://book-tracker-hj9m.onrender.com
- My repository: https://github.com/73795/book-tracker
- Partner's application: https://movie-tracker-h48m.onrender.com
- Partner's repository: https://github.com/alinkamalinka73686/movie-tracker

The applications run on a free hosting plan, so the first request may take about a minute.

## REST API

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/books` | Public API used by the partner |
| GET | `/books` | List all books |
| GET | `/books/{id}` | Get one book |
| GET | `/books/search?title=Dune` | Search by title |
| POST | `/books` | Create a book |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |
| GET | `/authors` | List authors |
| POST | `/authors` | Create an author |
| GET | `/categories` | List categories |
| GET | `/partner/movies` | Movies fetched by the backend from the partner API |

### Example: public API

Request:

```http
GET https://book-tracker-hj9m.onrender.com/api/books
```

Response:

```json
[
  {
    "id": 6,
    "title": "Quo Vadis",
    "author": "Henryk Sienkiewicz",
    "year": 1896,
    "genre": "Historical Fiction",
    "status": "COMPLETED",
    "rating": 10
  }
]
```

`status` is `PLANNED`, `IN_PROGRESS` or `COMPLETED`. `rating` is from 1 to 10 and is optional.

### Example: create a book

```http
POST https://book-tracker-hj9m.onrender.com/books
Content-Type: application/json
 
{
    "title": "The Kreutzer Sonata",
    "isbn": "9782291995517",
    "publicationYear": 1889,
    "authorId": 5,
    "categoryId": 14,
    "status": "COMPLETED",
    "rating": 7
}
```

`authorId` and `categoryId` must be IDs returned by `/authors` and `/categories`.

### Partner API

```http
GET https://movie-tracker-h48m.onrender.com/api/movies
```

```json
[
  {
    "id": 1,
    "title": "One day",
    "director": "Lone Scherfig",
    "year": 2011,
    "genre": "romantic drama",
    "watched": true
  }
]
```

If the partner API is unavailable, `/partner/movies` returns status 503, the page shows "Partner service is unavailable", and local features keep working.

## Architecture

```mermaid
flowchart LR
    U[User's browser] --> A[Book Tracker<br>Micronaut]
    U --> B[Movie Tracker<br>partner application]
    A --> DA[(Book database<br>PostgreSQL)]
    B --> DB[(Movie database)]
    A -- GET /api/movies --> B
    B -- GET /api/books --> A
```

## Running locally

Requirements: Java 21 and PostgreSQL.

1. Clone the repository:
   ```bash
   git clone https://github.com/73795/book-tracker.git
   cd book-tracker
   ```
2. Create a PostgreSQL database named `booktracker`.
3. Set the database password and start the application (PowerShell):
   ```powershell
   $env:DB_PASSWORD="your_password"
   .\gradlew.bat run
   ```
4. Open http://localhost:8080

Flyway creates the tables automatically.

| Variable | Default                                        |
|---|------------------------------------------------|
| `JDBC_URL` | `jdbc:postgresql://localhost:5432/booktracker` |
| `DB_USERNAME` | `postgres`                                     |
| `DB_PASSWORD` | required                                       |
| `PARTNER_MOVIES_URL` | `http://localhost:8081/api/movies`             |

## Screenshots

### My books (local data)

![Local books](screenshots/books.png)

### Partner's movies (external data)

![Partner movies](screenshots/movies.png)
 