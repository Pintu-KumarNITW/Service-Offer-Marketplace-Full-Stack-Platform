# Service & Offer Marketplace | Full-Stack Platform

A full-stack marketplace application that connects users with service providers. Users can explore service offers and book them, while providers can publish offers and manage their services.

<p align="center">
  <img src="https://img.shields.io/badge/React-18-61DAFB?style=for-the-badge&logo=react&logoColor=black" alt="React 18" />
  <img src="https://img.shields.io/badge/Spring%20Boot-3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white" alt="Spring Boot 3" />
  <img src="https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17" />
  <img src="https://img.shields.io/badge/MySQL-8.4-4479A1?style=for-the-badge&logo=mysql&logoColor=white" alt="MySQL 8.4" />
</p>

---

## Screenshots

### User Login
![User Login](Screenshots/Login_user.png)

### Provider Login
![Provider Login](Screenshots/Login_Provider.png)

### User View
![User View](Screenshots/User_view.png)

### Provider View
![Provider View](Screenshots/Provider_view.png)

---

## Overview

The **Service & Offer Marketplace** brings service providers and customers together on one platform. The frontend is built with React and Vite, while the backend exposes REST APIs using Spring Boot. MySQL stores application data, and JWT-based authentication secures protected operations.

## Key Features

- User registration and login.
- Separate `USER` and `PROVIDER` roles.
- JWT-based authentication and role-based authorization.
- BCrypt password hashing.
- Public offer browsing.
- Provider offer creation.
- User offer booking.
- Authenticated booking retrieval.
- OpenAPI / Swagger API documentation.
- Docker Compose configuration.
- Frontend and backend tests.

## Technology Stack

| Layer | Technologies |
|---|---|
| Frontend | React 18, Vite, JavaScript |
| Backend | Java 17, Spring Boot 3 |
| Security | Spring Security, JWT, BCrypt |
| Database | MySQL 8.4 |
| ORM | Spring Data JPA, Hibernate |
| API Documentation | OpenAPI, Swagger UI |
| Frontend Testing | Jest, React Testing Library |
| Backend Testing | JUnit, Spring Boot Test |
| Containerization | Docker, Docker Compose |

## Application Architecture

```text
             USER / PROVIDER
                    |
                    v
             React Frontend
                  (Vite)
                    |
                    v
             Spring Boot REST API
                    |
          +---------+---------+
          |         |         |
          v         v         v
       Security  Services  Controllers
        (JWT)    (Logic)   (REST APIs)
          |         |         |
          +---------+---------+
                    |
                    v
              Spring Data JPA
                    |
                    v
                 MySQL
```

## How It Works

1. A user registers or logs in with an account.
2. The backend authenticates the user and issues a JWT.
3. Providers create service offers.
4. Users browse the available offers.
5. Users book an offer.
6. Authenticated users can view their bookings.

## Project Structure

```text
Service-Offer-Marketplace-Full-Stack-Platform/
├── backend/
│   ├── src/main/java/app/
│   │   ├── config/
│   │   ├── controller/
│   │   ├── dto/
│   │   ├── model/
│   │   ├── repository/
│   │   ├── security/
│   │   └── service/
│   ├── src/test/
│   ├── Dockerfile
│   └── pom.xml
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   └── services/
│   ├── package.json
│   └── vite.config.js
├── Screenshots/
├── .env.example
├── docker-compose.yml
└── README.md
```

## Getting Started

### Prerequisites

- Java 17+
- Maven 3.9+
- Node.js 18+ and npm
- Docker Desktop

### 1. Clone the Repository

```bash
git clone https://github.com/Pintu-KumarNITW/Service-Offer-Marketplace-Full-Stack-Platform.git
cd Service-Offer-Marketplace-Full-Stack-Platform
```

### 2. Configure Environment Variables

Copy the example environment file and configure the required local values:

```bash
cp .env.example .env
```

### 3. Start the Backend and Database

From the project root:

```bash
docker compose up --build
```

The backend API is configured to run at `http://localhost:8080`.

### 4. Start the Frontend

In a separate terminal:

```bash
cd frontend
npm ci
npm run dev
```

Open `http://localhost:5173` in your browser.

## API Endpoints

| Method | Endpoint | Access | Description |
|---|---|---|---|
| POST | `/api/auth/register` | Public | Register an account |
| POST | `/api/auth/login` | Public | Log in |
| GET | `/api/offers` | Public | Browse offers |
| POST | `/api/offers` | PROVIDER | Create an offer |
| POST | `/api/offers/{id}/book` | USER | Book an offer |
| GET | `/api/bookings` | Authenticated | View bookings |

## API Documentation

When the backend is running, open Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Running Tests

### Backend

```bash
cd backend
mvn test
```

### Frontend

```bash
cd frontend
npm ci
npm test -- --runInBand
npm run build
```

## Security

- JWT-based stateless authentication.
- BCrypt password hashing.
- Spring Security role-based access control.
- Protected operations require authentication and the appropriate role.
- Local configuration is managed through environment variables.

## Future Improvements

- Service categories and search filters.
- Provider profiles and ratings.
- Booking status management.
- Online payment integration.

## Author

**Pintu Kumar**  
B.Tech, Electrical & Electronics Engineering  
National Institute of Technology, Warangal

[GitHub Profile](https://github.com/Pintu-KumarNITW)

---

If you find this project interesting, feel free to explore the repository.
