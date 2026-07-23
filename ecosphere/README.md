# EcoSphere — ESG Management Platform

> A complete Environmental, Social and Governance (ESG) management platform built with Java Spring Boot 3 + React 18 + MySQL.

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Architecture](#architecture)
3. [Tech Stack](#tech-stack)
4. [Project Structure](#project-structure)
5. [Prerequisites](#prerequisites)
6. [Database Setup](#database-setup)
7. [Backend Setup](#backend-setup)
8. [Frontend Setup](#frontend-setup)
9. [Running the Application](#running-the-application)
10. [Authentication](#authentication)
11. [API Reference](#api-reference)
12. [User Roles & Permissions](#user-roles--permissions)
13. [Core Business Modules](#core-business-modules)
14. [Environment Configuration](#environment-configuration)
15. [Troubleshooting](#troubleshooting)

---

## Project Overview

EcoSphere is an enterprise-grade ESG management solution that helps organisations track ESG metrics, manage governance tasks, run CSR initiatives, and engage employees through gamification. It includes:

- Carbon emissions tracking and reporting
- CSR activity management and employee participation
- Governance policy, audit, and compliance workflows
- Gamification with challenges, badges, rewards, and leaderboards
- User management, role-based access control, and notifications
- Excel/CSV exports and email notifications

---

## Architecture

The application follows a standard modern web architecture with a React single-page application front end, a Spring Boot REST API back end, and a MySQL database.

```
Client (React + Vite)
        │
        │  HTTPS / REST JSON (/api/**)
        ▼
Spring Boot API (backend)
    ├── SecurityConfig       — JWT auth, role-based access control, CORS
    ├── Controller layer     — REST endpoints for auth, users, ESG, social, governance, gamification, reports
    ├── Service layer        — business logic and orchestration
    ├── Repository layer     — Spring Data JPA repositories for database access
    ├── Entity layer         — Hibernate entities and mappings
    ├── DTO / Mapper layer   — request/response shapes and MapStruct converters
    ├── Exception handling   — global error translation to API responses
    ├── Scheduling          — cron jobs for reminders and recurring checks
    └── Email / Reporting    — Thymeleaf templates, Apache POI, OpenCSV
        │
        ▼
MySQL 8 database (ecosphere_db)
```

### Authentication Flow

1. Client sends `POST /api/auth/login` with email and password.
2. Back end returns `accessToken` and `refreshToken`.
3. Client stores tokens and includes `Authorization: Bearer <accessToken>` on protected requests.
4. If access token expires, client calls `POST /api/auth/refresh-token`.

---

## Tech Stack

### Backend

- Java 22
- Spring Boot 3.2.4
- Spring Security 6
- Spring Data JPA + Hibernate 6
- MySQL 8
- Maven
- MapStruct
- Lombok
- Jakarta Bean Validation
- Springdoc OpenAPI / Swagger UI
- Apache POI, OpenCSV, iText
- Thymeleaf

### Frontend

- React 18
- Vite 5
- Material UI v5
- React Router v6
- Axios
- Recharts
- date-fns

---

## Project Structure

```
ecosphere/
├── backend/                # Spring Boot application
│   ├── pom.xml
│   └── src/main/java/com/ecosphere/
│       ├── config/         # AppConfig, SecurityConfig, Cors, Swagger
│       ├── controller/     # REST controllers
│       ├── service/        # Business services
│       ├── repository/     # Spring Data JPA repos
│       ├── entity/         # Hibernate entities
│       ├── dto/            # Request/response DTOs
│       ├── mapper/         # MapStruct mappers
│       ├── security/       # JWT provider, filter, handlers
│       ├── exception/      # Global exception handler
│       ├── scheduler/      # Cron jobs and scheduled tasks
│       └── common/         # ApiResponse, PageResponse, common utilities
├── frontend/               # React application
│   ├── package.json
│   ├── vite.config.js
│   └── src/
│       ├── App.jsx         # Root route configuration
│       ├── main.jsx
│       ├── theme/          # MUI theme configuration
│       ├── context/        # AuthContext, NotificationContext
│       ├── layouts/        # MainLayout, AuthLayout
│       ├── routes/         # ProtectedRoute, AuthGuard
│       ├── services/       # api.js for backend requests
│       ├── components/     # UI and layout components
│       └── pages/          # Feature pages
└── database/
    ├── schema.sql          # Database schema creation scripts
    ├── seed.sql            # Seed data for development
    └── README.md
```

---

## Prerequisites

- Java JDK 22+
- Maven 3.9+
- Node.js 18+
- npm 9+
- MySQL 8+

---

## Database Setup

### 1. Create the database and tables

```bash
mysql -u root -p < database/schema.sql
```

### 2. Load seed data

```bash
mysql -u root -p < database/seed.sql
```

### 3. Verify database

```sql
USE ecosphere_db;
SHOW TABLES;
SELECT email, employee_id, role FROM users LIMIT 10;
```

---

## Backend Setup

### 1. Configure database connection

Update `backend/src/main/resources/application.yml` for your local MySQL credentials, or set environment variables.

Sample config:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/ecosphere_db?useSSL=false&serverTimezone=UTC
    username: root
    password: yourpassword
  jpa:
    hibernate:
      ddl-auto: validate
    show-sql: false
```

### 2. Build the backend

```bash
cd backend
gradlew clean install -DskipTests
```

### 3. Run the backend

```bash
cd backend
mvn spring-boot:run
```

The backend server should start on:

- `http://localhost:8080`

Swagger UI is available at:

- `http://localhost:8080/api/swagger-ui.html`

---

## Frontend Setup

### 1. Install packages

```bash
cd frontend
npm install
```

### 2. Run development server

```bash
npm run dev
```

Frontend runs at:

- `http://localhost:5173`

---

## Running the Application

1. Start MySQL and ensure the database is available.
2. Start the backend via Maven.
3. Start the frontend via Vite.
4. Open `http://localhost:5173` in your browser.

---

## Authentication

### Endpoints

- `POST /api/auth/login`
- `POST /api/auth/register`
- `POST /api/auth/refresh-token`
- `POST /api/auth/logout`
- `POST /api/auth/forgot-password`
- `POST /api/auth/reset-password`
- `POST /api/auth/change-password`
- `GET /api/auth/me`

### JWT token flow

- Access tokens are issued for normal API calls.
- Refresh tokens are used to renew expired access tokens.
- The frontend automatically retries with a refresh token when a 401 occurs.

---

## API Reference

The backend is organized into REST resource groups under `/api`:

- `/api/auth` — authentication and token management
- `/api/users` — user management and profile endpoints
- `/api/environmental` — emission factors, carbon transactions, goals
- `/api/social` — CSR activities, participations, diversity metrics
- `/api/governance` — policies, audits, compliance issues
- `/api/gamification` — challenges, badges, rewards, leaderboard
- `/api/reports` — report downloads and summaries

Use the Swagger UI for detailed request/response shapes.

---

## User Roles & Permissions

The system supports role-based access control. Common roles include:

- `EMPLOYEE` — standard user access
- `MANAGER` — team and department management
- `ADMIN` — full system administration, user and policy management

Permissions vary by endpoint and functionality.

---

## Core Business Modules

### Environmental

- Emission factors
- Carbon transactions
- Environmental goals
- Summary dashboards and reports

### Social

- CSR activities
- Employee participation management
- Diversity metrics tracking

### Governance

- Policy management
- Audits and compliance issue tracking
- Acknowledgement workflows

### Gamification

- Challenges and participations
- Badges and rewards
- Leaderboard and points tracking

### Reports

- Export data to Excel / CSV
- Generate ESG reports for stakeholders

---

## Environment Configuration

### Backend variables

Set these either in `application.yml` or environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`
- `JWT_SECRET`
- `MAIL_HOST`
- `MAIL_USERNAME`
- `MAIL_PASSWORD`

### Frontend variables

If required, add `.env` values in `frontend/` to override the API base URL.

---

## Troubleshooting

### `422 Unprocessable Entity` on register

This usually means validation failed. Check the frontend form values and the backend validation rules for email format, password strength, and required fields.

### `409 Conflict` on register

This indicates duplicate data, typically duplicate email or employee ID.

### Sidebar rendering errors

If the app fails with `EcoIcon is not defined`, ensure `frontend/src/components/layout/Sidebar.jsx` imports the icon correctly.

---

## Notes

- The repository includes a `docs/README.md` with additional documentation.
- Use the Swagger UI to inspect all backend endpoints and payloads.
- This README is the main entry point for developers and should be kept in sync with the codebase.
