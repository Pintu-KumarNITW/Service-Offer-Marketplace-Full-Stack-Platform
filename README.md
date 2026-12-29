# Service & Offer Marketplace Full-Stack Platform

A full-stack marketplace demo where service providers can publish offers and users can browse and book them.

## Tech stack

- **Frontend:** React 18, Vite, JavaScript
- **Backend:** Java 17, Spring Boot 3, Spring Security, Spring Data JPA
- **Database:** MySQL 8.4
- **Authentication:** JWT and BCrypt password hashing
- **API documentation:** OpenAPI / Swagger UI
- **Testing:** Jest, React Testing Library, JUnit, Spring Boot Test
- **Local environment:** Docker Compose

## Features

- Register and sign in as a `USER` or `PROVIDER`.
- Publicly browse available offers.
- Providers can create offers.
- Users can book offers.
- Authenticated users can view bookings associated with their account.
- Role-based API access is enforced by Spring Security.

## Project structure

```text
marketplace/
├── backend/
│   ├── src/main/java/app/
│   │   ├── config/       # Spring and OpenAPI configuration
│   │   ├── controller/   # REST endpoints and API error handling
│   │   ├── dto/          # Request and response records
│   │   ├── model/        # JPA entities
│   │   ├── repository/   # Database access
│   │   ├── security/     # JWT services and request filter
│   │   └── service/      # Marketplace business logic
│   ├── src/test/         # Backend tests
│   ├── Dockerfile
│   └── pom.xml
├── frontend/
│   ├── src/components/   # React UI components
│   ├── src/services/     # API helper and tests
│   ├── App.jsx
│   ├── package.json
│   └── vite.config.js
├── .env.example
├── .gitignore
└── docker-compose.yml
```

## Prerequisites

- Java 17 or later
- Maven 3.9+
- Node.js 18+ and npm
- Docker Desktop (recommended for the database and backend)

## Run with Docker Compose

1. From the project root, optionally copy `.env.example` to `.env` and change the local values.
2. Start the database and backend:

   ```bash
   docker compose up --build
   ```

3. The backend API is available at `http://localhost:8080`.
4. Swagger UI is available at `http://localhost:8080/swagger-ui.html`.

The Compose defaults are intended only for local development. Set strong environment values before deploying anywhere public.

## Run the frontend

In a second terminal, from the project root:

```bash
cd frontend
npm ci
npm run dev
```

Open `http://localhost:5173`. Vite proxies `/api` requests to the backend at `http://localhost:8080`.

## Run tests

Backend (from `backend/`):

```bash
mvn test
```

Frontend (from `frontend/`):

```bash
npm ci
npm test -- --runInBand
npm run build
```

## Main API endpoints

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register an account |
| POST | `/api/auth/login` | Public | Log in |
| GET | `/api/offers` | Public | List offers |
| POST | `/api/offers` | PROVIDER | Create an offer |
| POST | `/api/offers/{id}/book` | USER | Book an offer |
| GET | `/api/bookings` | Authenticated | List the current user's bookings |

## Typical demo flow

1. Register an account with role `PROVIDER` and sign in.
2. Create a service offer.
3. Register a second account with role `USER` and sign in.
4. Browse the offer and book it.
5. View the booking in the bookings section.

## Notes

- Passwords are stored using BCrypt hashing; raw passwords are not stored.
- JWTs are used for stateless API authentication and currently expire after one hour.
- The database schema is managed with Hibernate `ddl-auto=update` for this demo. For production, use a migration tool such as Flyway or Liquibase and review deployment security settings.
- Do not commit real credentials, production secrets, database dumps, or local `.env` files.
