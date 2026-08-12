# URL Shortener

A minimal Spring Boot URL shortener, built as a hands-on learning project to practice **containerization, CI/CD, and cloud deployment** — skills later reapplied to a companion project, the [Library Management API](#).

The application itself is deliberately kept small: one entity, a create endpoint, and a redirect endpoint. The real focus of this project is everything *around* the code — Docker, Docker Compose, GitHub Actions, and deploying to a real cloud platform.

## Live Deployment

**Base URL:** `https://url-shortener-production-c577.up.railway.app`

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot (Web, Data JPA, Validation) |
| Database | MySQL 8.0 |
| Containerization | Docker, Docker Compose |
| CI | GitHub Actions |
| Deployment | Railway |

## Architecture

```
Controller  →  Service  →  Repository  →  MySQL
    ↑             ↓
   DTO         Entity
```

- **`UrlMapping`** (entity) — `id`, `shortUrl` (unique), `originalUrl`
- **`UrlMappingRepository`** — Spring Data JPA repository, including a `findByShortUrl` lookup
- **`UrlMappingService`** — generates an 8-character short code (`UUID`-based) and handles create/lookup logic
- **`CreateUrlDto`** — request body shape for creating a short URL, decoupled from the entity
- **`UrlMappingController`** — exposes the two REST endpoints below

## API Endpoints

| Method | Path | Description | Success Response |
|---|---|---|---|
| `POST` | `/api/urls` | Create a short URL from a long one | `201 Created` + JSON body |
| `GET` | `/api/urls/{shortCode}` | Redirect to the original URL | `302 Found` (or `404` if not found) |

**Example request:**
```bash
curl -X POST https://url-shortener-production-c577.up.railway.app/api/urls \
  -H "Content-Type: application/json" \
  -d '{"originalUrl": "https://en.wikipedia.org/wiki/Docker_(software)"}'
```

**Example response:**
```json
{
  "id": 1,
  "originalUrl": "https://en.wikipedia.org/wiki/Docker_(software)",
  "shortUrl": "a1b2c3d4"
}
```

## Running Locally

**Prerequisites:** Java 17, Maven (or use the bundled `mvnw`), a running MySQL instance.

1. Copy `src/main/resources/application.properties.example` to `application.properties` and fill in your local MySQL credentials.
2. Create the database:
   ```sql
   CREATE DATABASE url_shortener_db;
   ```
3. Run the app (via IntelliJ, or):
   ```bash
   ./mvnw spring-boot:run
   ```

The app starts on `http://localhost:8080`.

## Running with Docker Compose

Copy `docker-compose.yml.example` to `docker-compose.yml` and fill in a real MySQL root password, then:

```bash
docker compose up --build
```

This builds the app image (via a multi-stage Dockerfile — Maven + JDK to compile, then a lightweight JRE image to run) and starts it alongside a MySQL container on a shared internal network. The app connects to MySQL using the `DB_HOST` environment variable, which defaults to `localhost` for local (non-Docker) runs and is overridden to the container's service name (`db`) inside Compose.

## CI/CD

Every push to `main` triggers a GitHub Actions workflow (`.github/workflows/ci.yml`) that:

1. Checks out the code
2. Installs JDK 17
3. Spins up a temporary MySQL service container
4. Builds the project and runs the full test suite against it

This catches "works on my machine" issues automatically, on a clean environment, before anything is deployed.

## Deployment

The app is deployed on **Railway**, built directly from the same multi-stage `Dockerfile` used for local Docker Compose — no separate deployment-specific build process. A managed MySQL instance runs alongside it as a second Railway service, connected via environment variables (`SPRING_DATASOURCE_URL`, `SPRING_DATASOURCE_USERNAME`, `SPRING_DATASOURCE_PASSWORD`).

## What This Project Was For

This project's scope was intentionally kept minimal — no feature creep beyond a create endpoint and a redirect endpoint — so that the actual learning goal stayed front and center: taking a working Spring Boot app all the way from a laptop to a live, containerized, CI-tested, cloud-deployed service.
