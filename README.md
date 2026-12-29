# Service & Offer Marketplace | Full-Stack Platform

\<p align="center">   A full-stack web application that connects service providers with users through a simple service and offer booking platform. \</p>

\<p align="center">   \<img src="[https://img.shields.io/badge/React-18-61DAFB?style=for-the-badge&logo=react&logoColor=black](https://img.shields.io/badge/React-18-61DAFB?style=for-the-badge\&logo=react\&logoColor=black)" />   \<img src="[https://img.shields.io/badge/Spring%20Boot-3-6DB33F?style=for-the-badge&logo=springboot&logoColor=white](https://img.shields.io/badge/Spring%20Boot-3-6DB33F?style=for-the-badge\&logo=springboot\&logoColor=white)" />   \<img src="[https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge\&logo=openjdk\&logoColor=white)" />   \<img src="[https://img.shields.io/badge/MySQL-8.4-4479A1?style=for-the-badge&logo=mysql&logoColor=white](https://img.shields.io/badge/MySQL-8.4-4479A1?style=for-the-badge\&logo=mysql\&logoColor=white)" /> \</p>

---

## Overview

The **Service & Offer Marketplace** is a full-stack application designed to bring service providers and customers together on a single platform.

Service providers can register, publish service offers and manage their offerings, while users can explore available services, book offers and view their bookings.

The application uses a React-based frontend and a Spring Boot REST API backend, with MySQL for persistent data storage and JWT-based authentication for secure access.

## Key Features

### User & Provider Management

- User registration and login.
- Separate roles for `USER` and `PROVIDER`.
- JWT-based authentication.
- BCrypt password hashing.
- Role-based authorization.

### Service & Offer Management

- Browse publicly available service offers.
- Providers can create and publish offers.
- Organized REST API endpoints for offer operations.

### Booking Management

- Users can book available service offers.
- Authenticated users can view their bookings.
- Booking data is associated with individual accounts.

### Developer Features

- RESTful API architecture.
- OpenAPI / Swagger API documentation.
- Docker Compose-based local environment.
- Frontend and backend automated tests.

## Technology Stack

| Layer             | Technologies                 |
| ----------------- | ---------------------------- |
| Frontend          | React 18, Vite, JavaScript   |
| Backend           | Java 17, Spring Boot 3       |
| Security          | Spring Security, JWT, BCrypt |
| Database          | MySQL 8.4                    |
| ORM               | Spring Data JPA, Hibernate   |
| API Documentation | OpenAPI, Swagger UI          |
| Frontend Testing  | Jest, React Testing Library  |
| Backend Testing   | JUnit, Spring Boot Test      |
| Containerization  | Docker, Docker Compose       |

## Application Architecture

```text
             USER / PROVIDER
                    |
                    v
             React Frontend
               (Vite)
                    |
                    v
             REST API Layer
             (Spring Boot)
                    |
          +---------+---------+
          |         |         |
          v         v         v
       Security  Services  Controllers
       (JWT)     (Logic)   (REST APIs)
          |         |         |
          +---------+---------+
                    |
                    v
              Spring Data JPA
                    |
                    v
                MySQL 8.4
```

## How the Application Works

1. A user registers with either the `USER` or `PROVIDER` role.
2. The application authenticates the user and issues a JWT.
3. Providers create and publish their service offers.
4. Users browse the available offers.
5. Users select an offer and place a booking.
6. Authenticated users can access their associated bookings.

## Project Structure

```text
Service-Offer-Marketplace-Full-Stack-Platform/
│
├── backend/
│   ├── src/
│   │   ├── main/java/app/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── model/
│   │   │   ├── repository/
│   │   │   ├── security/
│   │   │   └── service/
│   │   │
│   │   └── test/
│   ├── Dockerfile
│   └── pom.xml
│
├── frontend/
│   ├── src/
│   │   ├── components/
│   │   └── services/
│   ├── App.jsx
│   ├── package.json
│   └── vite.config.js
│
├── .env.example
├── .gitignore
├── docker-compose.yml
└── README.md
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java 17 or later
- Maven 3.9+
- Node.js 18+ and npm
- Docker Desktop

### 1. Clone the Repository

```bash
git clone https://github.com/Pintu-KumarNITW/Service-Offer-Marketplace-Full-Stack-Platform.git

cd Service-Offer-Marketplace-Full-Stack-Platform
```

### 2. Configure Environment Variables

Copy the example environment file and configure the local values:

```bash
cp .env.example .env
```

Update the database and application configuration if required.

### 3. Start Backend and Database

From the project root:

```bash
docker compose up --build
```

The backend API will be available at:

```text
http://localhost:8080
```

### 4. Start the Frontend

Open another terminal:

```bash
cd frontend
npm ci
npm run dev
```

Open the application:

```text
http://localhost:5173
```

## API Endpoints

| Method | Endpoint                | Access        | Description      |
| ------ | ----------------------- | ------------- | ---------------- |
| POST   | `/api/auth/register`    | Public        | Register account |
| POST   | `/api/auth/login`       | Public        | User login       |
| GET    | `/api/offers`           | Public        | Browse offers    |
| POST   | `/api/offers`           | PROVIDER      | Create offer     |
| POST   | `/api/offers/{id}/book` | USER          | Book an offer    |
| GET    | `/api/bookings`         | Authenticated | View bookings    |

### API Documentation

Swagger UI:

```text
http://localhost:8080/swagger-ui.html
```

## Running Tests

### Backend Tests

```bash
cd backend
mvn test
```

### Frontend Tests

```bash
cd frontend
npm ci
npm test -- --runInBand
npm run build
```

## Security Implementation

- JWT tokens provide stateless authentication.
- BCrypt is used for password hashing.
- Spring Security enforces role-based API access.
- Protected operations require appropriate authentication and authorization.
- Environment variables are used for local configuration.

## Learning & Implementation

While building this project, the main areas of implementation include:

- Connecting a React frontend with a Spring Boot backend.
- Designing REST APIs for marketplace operations.
- Implementing authentication and role-based authorization.
- Managing application data using MySQL and Spring Data JPA.
- Organizing backend code into controllers, services and repositories.
- Running application services using Docker Compose.
- Writing frontend and backend tests.

## Future Improvements

- Add service categories and search filters.
- Introduce provider profiles and ratings.
- Add booking status management.
- Integrate online payment functionality.
- Improve the marketplace interface and user experience.

## Author

**Pintu Kumar**

B.Tech | Electrical & Electronics Engineering
National Institute of Technology, Warangal

- GitHub: [@Pintu-KumarNITW](https://github.com/Pintu-KumarNITW)

---

\<p align="center">
&#x20; If you find this project interesting, feel free to explore the repository.
\</p>
