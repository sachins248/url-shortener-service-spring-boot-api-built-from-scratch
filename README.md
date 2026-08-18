# URL Shortener Service

A URL shortener API built from scratch with Java 21 and Spring Boot 3. I wrote this to have a production-grade example of the full backend stack: REST endpoints, a PostgreSQL database managed with Flyway migrations, integration tests running against a real database via Testcontainers, and a one-command local setup with Docker Compose.

## What it does

Two endpoints:

- `POST /links` — accepts a JSON body with a URL, generates a 7-character Base62 slug, persists the mapping, and returns the slug and the full shortened URL.
- `GET /{slug}` — looks up the slug, issues a `302 Found` redirect to the original URL, and atomically increments a click counter.

## Tech stack

| Layer | Choice |
|---|---|
| Runtime | Java 21 |
| Framework | Spring Boot 3.3 |
| Database | PostgreSQL 16 |
| Migrations | Flyway |
| ORM | Spring Data JPA / Hibernate |
| Testing | JUnit 5, Testcontainers |
| Build | Maven |

## Project layout

```
src/
  main/
    java/com/sachins248/urlshortener/
      UrlShortenerApplication.java   # entry point
      controller/
        UrlShortenerController.java  # POST /links, GET /{slug}
      service/
        UrlShortenerService.java     # slug generation and resolution logic
      repository/
        UrlMappingRepository.java    # Spring Data JPA interface
      model/
        UrlMapping.java              # JPA entity
      util/
        Base62Slug.java              # random Base62 slug generator
      dto/
        CreateLinkRequest.java
        CreateLinkResponse.java
    resources/
      application.properties
      db/migration/
        V1__create_url_mappings.sql  # initial schema
  test/
    ...                              # unit and integration tests (coming next)
```

## What exists now

This is the initial commit. The `Base62Slug` utility is fully implemented — 62-character alphabet (`0-9a-zA-Z`), `SecureRandom`, default 7-character length. The entity, repository interface, service, and controller carry their full signatures and docstrings; the method bodies ship in the next commit once the test harness is in place.

## Running locally

Requires Docker for the database:

```bash
# Start PostgreSQL (docker-compose ships in a later commit)
docker run -e POSTGRES_DB=urlshortener -e POSTGRES_USER=postgres \
           -e POSTGRES_PASSWORD=postgres -p 5432:5432 postgres:16

# Build and run
./mvnw spring-boot:run
```

## Running tests

```bash
./mvnw test
```

Integration tests use Testcontainers and spin up a real PostgreSQL container — no manual setup needed beyond Docker being available.
