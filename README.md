# Service & Offer Marketplace

A full-stack web application that brings customers and service providers onto one platform. Customers can browse available offers and book services, while providers can create and publish offers through a role-based interface.

<p align="center">
  <img src="https://img.shields.io/badge/Frontend-React%2018-61DAFB?style=flat-square&logo=react&logoColor=black" alt="React 18" />
  <img src="https://img.shields.io/badge/Backend-Spring%20Boot%203-6DB33F?style=flat-square&logo=springboot&logoColor=white" alt="Spring Boot 3" />
  <img src="https://img.shields.io/badge/Language-Java%2017-ED8B00?style=flat-square&logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/Database-MySQL%208.4-4479A1?style=flat-square&logo=mysql&logoColor=white" alt="MySQL 8.4" />
  <img src="https://img.shields.io/badge/Container-Docker%20Compose-2496ED?style=flat-square&logo=docker&logoColor=white" alt="Docker Compose" />
</p>

## Project Overview

The application supports two account roles with different permissions:

- **Customer (`USER`):** register or log in, browse service offers, book an offer, and view bookings they have placed.
- **Provider (`PROVIDER`):** register or log in, publish service offers, and view bookings placed for their offers.

The frontend is built with React and Vite. A Spring Boot REST API handles authentication, authorization, offer and booking operations, while MySQL persists application data.

## What I Implemented

- Separate customer and provider experiences based on the authenticated role.
- REST endpoints for registration, login, offer browsing, offer creation and bookings.
- JWT-based stateless authentication for protected API requests.
- Role-based access rules for provider-only offer creation and customer-only booking.
- BCrypt password hashing through Spring Security.
- JPA entities and repositories for users, offers and bookings.
- Docker Compose setup for the MySQL database and backend service.
- OpenAPI/Swagger integration for exploring the backend API.
- Frontend and backend test setup.

## Technology Stack

| Area | Tools |
|---|---|
| Frontend | React 18, JavaScript, Vite |
| Backend | Java 17, Spring Boot 3.3.5 |
| API | Spring Web, REST |
| Security | Spring Security, JWT, BCrypt |
| Database | MySQL 8.4 |
| Persistence | Spring Data JPA, Hibernate |
| API documentation | Springdoc OpenAPI, Swagger UI |
| Testing | Jest, React Testing Library, JUnit, Spring Boot Test |
| Development & deployment | Maven, Docker, Docker Compose |

## Application Flow

1. A customer or provider creates an account or logs in.
2. The backend validates credentials and returns a JWT.
3. The frontend uses the token when calling protected endpoints.
4. Providers publish offers; customers browse the public offers list.
5. A logged-in customer books an offer.
6. Customers can view bookings they placed, while providers can view bookings associated with their offers.

## Architecture

```text
┌─────────────────────────────┐
│       React + Vite          │
│  Customer / Provider UI     │
└──────────────┬──────────────┘
               │ HTTP + JSON
               ▼
┌─────────────────────────────┐
│      Spring Boot API        │
│  Controllers and Services   │
│  JWT Filter + Security      │
└──────────────┬──────────────┘
               │ Spring Data JPA
               ▼
┌─────────────────────────────┐
│          MySQL 8.4          │
│    Users · Offers · Bookings│
└─────────────────────────────┘
```

## Repository Structure

```text
.
├── backend/
│   ├── src/main/java/app/
│   │   ├── config/       # Security and OpenAPI configuration
│   │   ├── controller/   # REST endpoints
│   │   ├── dto/          # Request and response objects
│   │   ├── model/        # User, Offer and Booking entities
│   │   ├── repository/   # Data access
│   │   ├── security/     # JWT filter and service
│   │   └── service/      # Application logic
│   ├── src/test/
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   ├── services/
│   │   └── App.jsx
│   └── package.json
├── Screenshots/
├── .env.example
└── docker-compose.yml
```

## Run Locally

### Prerequisites

- Java 17 or later
- Maven
- Node.js and npm
- Docker Desktop with Docker Compose

### 1. Clone the repository

```bash
git clone https://github.com/Pintu-KumarNITW/Service-Offer-Marketplace-Full-Stack-Platform.git
cd Service-Offer-Marketplace-Full-Stack-Platform
```

### 2. Configure environment variables

Create a local `.env` file from the example.

**macOS / Linux / Git Bash**

```bash
cp .env.example .env
```

**Windows Command Prompt**

```bat
copy .env.example .env
```

**Windows PowerShell**

```powershell
Copy-Item .env.example .env
```

The example values are intended for local development only. Use strong, private values for any deployed environment.

### 3. Start MySQL and the backend

From the repository root:

```bash
docker compose up --build
```

The MySQL database and backend API are started by Docker Compose. The backend is exposed at `http://localhost:8080`. The React frontend is started separately in the next step.

### 4. Start the frontend

Open another terminal:

```bash
cd frontend
npm ci
npm run dev
```

Open the local Vite URL shown in the terminal (normally `http://localhost:5173`).

## API Overview

All endpoints are prefixed with `/api`.

| Method | Endpoint | Access | Purpose |
|---|---|---|---|
| POST | `/auth/register` | Public | Create an account |
| POST | `/auth/login` | Public | Authenticate an account |
| GET | `/offers` | Public | Browse available offers |
| POST | `/offers` | Provider | Publish an offer |
| POST | `/offers/{id}/book` | Customer | Book an offer |
| GET | `/bookings` | Authenticated (`USER` / `PROVIDER`) | Retrieve bookings relevant to the signed-in account |

### API documentation

With the backend running, open Swagger UI:

[`http://localhost:8080/swagger-ui.html`](http://localhost:8080/swagger-ui.html)

## Run Tests

The repository includes backend API/security tests and frontend component/API utility tests.

**Backend**

```bash
cd backend
mvn test
```

**Frontend**

```bash
cd frontend
npm test -- --runInBand
npm run build
```

## Security Notes

- Authentication is stateless and uses JWT.
- Passwords are hashed with BCrypt.
- Spring Security enforces role-based access to protected operations.
- Environment-specific secrets are supplied through environment variables; do not commit a real `.env` file.

## Possible Next Steps

- Add service categories and offer search/filtering.
- Add provider profiles and customer ratings.
- Add booking status updates and notifications.
- Explore a payment workflow.

## Author

**Pintu Kumar**  
B.Tech, Electrical & Electronics Engineering  
National Institute of Technology, Warangal

[GitHub Profile](https://github.com/Pintu-KumarNITW)

---

## Application Screenshots

The screenshots below show the customer and provider interfaces.

### Customer Login
![Customer Login](Screenshots/Login_user.png)

### Provider Login
![Provider Login](Screenshots/Login_Provider.png)

### Customer Dashboard
![Customer Dashboard](Screenshots/User_view.png)

### Provider Dashboard
![Provider Dashboard](Screenshots/Provider_view.png)
