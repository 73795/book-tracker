
# Micronaut: Building a Java REST Application

## Authors and Contributions

**Team members:**

- **Banu Asgarova** — Student ID: 73795 — GitHub: [BanuAsgarova73795](https://github.com/73795)
    - Developed the Library Catalogue application
    - Implemented the Java REST API using Micronaut
    - Created the PostgreSQL database structure and Flyway migrations
    - Developed the frontend using HTML, CSS and JavaScript
    - Implemented validation, error handling and application tests
    - Prepared and demonstrated the practical implementation

- **Alina Muradova** — Student ID: 73686 — GitHub: [alinkamalinka73686](https://github.com/alinkamalinka73686)
    - Prepared the theoretical part of the presentation
    - Explained Micronaut concepts, architecture and framework features
    - Prepared the theoretical presentation slides
    - Prepared speaker notes for the theoretical part
    - Researched Micronaut Data and database integration

## Links

- GitHub repository: https://github.com/73795/library-catalogue
- YouTube recording: [Add shared YouTube recording URL]
- PowerPoint: [presentation.pptx](presentation.pptx)
- PDF: Not included.
- Hosted demo: https://library-catalogue.onrender.com/

## Learning Objectives

After watching this presentation, viewers should understand:

- What Micronaut is and how it works.
- How to create a Java REST application using Micronaut.
- How controllers, services and repositories work together.
- How to connect a Micronaut application to PostgreSQL.
- How to use Micronaut Data and Flyway migrations.
- How to implement CRUD operations.
- How to validate user input and handle HTTP errors.
- How to create a simple frontend that communicates with a REST API.
- How to test and deploy a Java web application.

## Contents and Timestamps

*Final timestamps will be added after recording.*

- 00:00 Introduction
- [Time] Introduction to Micronaut
- [Time] Micronaut architecture and project structure
- [Time] Java application implementation
- [Time] PostgreSQL database and Flyway migrations
- [Time] REST API and CRUD operations
- [Time] Frontend implementation
- [Time] Validation and error handling
- [Time] Testing and application demonstration
- [Time] Deployment
- [Time] Conclusion

## Application Overview

The practical part of this presentation demonstrates a Library Catalogue web application.

The application allows users to manage books, authors and categories.

Users can:

- View all books.
- Add new books and authors.
- Edit existing books.
- Delete books.
- Search for books by title.
- View book authors and categories.

### Technologies

- Java 21
- Micronaut 4.10.18
- Gradle
- PostgreSQL 18
- Micronaut Data JDBC
- Flyway
- HTML
- CSS
- JavaScript
- JUnit 5

### Application Architecture

The application uses a layered architecture:

1. **Frontend** — HTML, CSS and JavaScript provide the user interface.
2. **Controller** — receives HTTP requests and returns responses.
3. **Service** — contains application logic.
4. **Repository** — communicates with the database using Micronaut Data.
5. **Database** — PostgreSQL stores books, authors and categories.

The frontend communicates with the backend through REST API requests using HTTP and JSON.

## Prerequisites and Setup

### Requirements

- JDK 21
- Gradle Wrapper (included in the repository)
- PostgreSQL database
- IntelliJ IDEA or another Java IDE

### Configuration

The application uses environment variables for database configuration:

- `JDBC_URL` — PostgreSQL connection URL.
- `DB_USERNAME` — database username.
- `DB_PASSWORD` — database password.

Do not commit database credentials to the repository.

Example local database configuration:

- Database: `library_catalogue`
- Host: `localhost`
- Port: `5432`

### Build the Application

On Windows:

```powershell
.\gradlew.bat clean build
```

### Run the Application

On Windows:

```powershell
.\gradlew.bat run
```

The application runs at:

`http://localhost:8080`

The frontend is available at:

`http://localhost:8080/`

Swagger UI is available at:

`http://localhost:8080/swagger-ui/`

## API and Database

### Main API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | `/books` | Get all books |
| GET | `/books/{id}` | Get a book by ID |
| POST | `/books` | Create a book |
| PUT | `/books/{id}` | Update a book |
| DELETE | `/books/{id}` | Delete a book |
| GET | `/books/search?title=...` | Search books by title |
| GET | `/authors` | Get all authors |
| POST | `/authors` | Create an author |
| GET | `/categories` | Get all categories |

### Database Structure

The PostgreSQL database contains three main tables:

- `authors` — stores author information.
- `categories` — stores book categories.
- `books` — stores book information and references authors and categories.

The `books` table contains foreign keys referencing the `authors` and `categories` tables.

### Database Migrations

Flyway manages database schema changes and sample data.

The migration files are located in:

`src/main/resources/db/migration/`

## Verification and Deployment

### Testing

The application was tested using:

- JUnit tests.
- HTTP requests in IntelliJ IDEA.
- Swagger UI.
- Manual frontend testing.
- PostgreSQL queries.

Verified examples include:

- Successful retrieval of books.
- Creating, updating and deleting books.
- HTTP 404 response when a book does not exist.
- HTTP 400 response when the book title is empty.

### Deployment

The PostgreSQL database is hosted on Neon.

The Java web application is being deployed using Render.

Public application URL: https://library-catalogue.onrender.com/

The application is publicly accessible through the web browser.

### Screenshots

Screenshots and technical evidence will be stored in the `doc/` directory.

## References

- [Micronaut Official Documentation](https://docs.micronaut.io/)
- [Micronaut Data Documentation](https://micronaut-projects.github.io/micronaut-data/latest/guide/)
- [Gradle Documentation](https://docs.gradle.org/)
- [PostgreSQL Documentation](https://www.postgresql.org/docs/)
- [Flyway Documentation](https://documentation.red-gate.com/flyway)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
