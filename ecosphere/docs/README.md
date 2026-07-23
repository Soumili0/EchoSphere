# EcoSphere — ESG Management Platform

> An enterprise-grade Environmental, Social and Governance (ESG) management platform built with Java Spring Boot 3 + React 18 + MySQL 8.

---

## Table of Contents

1. [Project Overview](#1-project-overview)
2. [Tech Stack](#2-tech-stack)
3. [Architecture](#3-architecture)
4. [Project Structure](#4-project-structure)
5. [Prerequisites](#5-prerequisites)
6. [Database Setup](#6-database-setup)
7. [Backend Setup](#7-backend-setup)
8. [Frontend Setup](#8-frontend-setup)
9. [Default Login Credentials](#9-default-login-credentials)
10. [API Reference](#10-api-reference)
11. [User Roles & Permissions](#11-user-roles--permissions)
12. [Core Business Rules](#12-core-business-rules)
13. [Module Overview](#13-module-overview)
14. [Environment Variables](#14-environment-variables)
15. [Running in Production](#15-running-in-production)

---

## 1. Project Overview

EcoSphere integrates ESG tracking directly into day-to-day operations. It enables organisations to:

- Track and calculate **carbon emissions** across departments
- Run **CSR activities** and measure employee participation
- Manage **governance policies**, audits and compliance issues
- Motivate employees through **gamification** — challenges, XP points, badges and rewards
- Generate **reports** (Excel / CSV) and view real-time dashboards
- Send **notifications** (in-app + email) for all key events

---

## 2. Tech Stack

### Backend
| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.2 |
| Security | Spring Security 6 + JWT (jjwt 0.12) |
| ORM | Spring Data JPA + Hibernate 6 |
| Database | MySQL 8 |
| Build | Maven 3.9 |
| Mapping | MapStruct 1.5 |
| Boilerplate | Lombok |
| Validation | Jakarta Bean Validation |
| API Docs | Springdoc OpenAPI 2 (Swagger UI) |
| Email | Spring Mail + Thymeleaf templates |
| Reports | Apache POI 5 (Excel) + OpenCSV 5 (CSV) |
| Scheduler | Spring @Scheduled |

### Frontend
| Layer | Technology |
|---|---|
| Framework | React 18 |
| Build Tool | Vite 5 |
| UI Library | Material UI (MUI) v5 |
| HTTP Client | Axios 1.6 |
| Routing | React Router v6 |
| Charts | Recharts 2 |
| State | React Context API |
| Date Utils | date-fns 3 |

---

## 3. Architecture

```
Client (React)
    │  HTTPS / REST JSON
    ▼
Spring Boot API  (/api/**)
    ├── SecurityConfig   — JWT filter, RBAC, CORS
    ├── Controllers      — REST endpoints
    ├── Services         — Business logic
    ├── Repositories     — Spring Data JPA
    ├── Entities         — Hibernate ORM
    └── Scheduler        — Cron jobs (compliance, reminders)
    │
    ▼
MySQL 8  (ecosphere_db)
```

**Authentication flow:**
1. Client sends `POST /api/auth/login` with email + password
2. Server returns `accessToken` (24 h) + `refreshToken` (7 days)
3. Client attaches `Authorization: Bearer <accessToken>` to every request
4. On 401, client auto-calls `POST /api/auth/refresh-token` to get new tokens

---

## 4. Project Structure

```
ecosphere/
├── backend/                        ← Spring Boot application
│   ├── pom.xml
│   └── src/main/java/com/ecosphere/
│       ├── EcoSphereApplication.java
│       ├── config/                 ← AppConfig, SecurityConfig, SwaggerConfig
│       ├── controller/             ← REST controllers (10 controllers)
│       ├── service/                ← Business services (16 services)
│       ├── repository/             ← Spring Data JPA repos (27 repos)
│       ├── entity/                 ← Hibernate entities (27 entities)
│       ├── dto/                    ← Data Transfer Objects
│       ├── mapper/                 ← MapStruct mappers (15 mappers)
│       ├── security/               ← JWT provider, filter, handlers
│       ├── exception/              ← Global exception handler
│       ├── scheduler/              ← EsgScheduler (cron jobs)
│       └── common/                 ← BaseEntity, ApiResponse, PageResponse
│
├── frontend/                       ← React + Vite application
│   ├── package.json
│   ├── vite.config.js
│   └── src/
│       ├── App.jsx                 ← Root routes
│       ├── main.jsx
│       ├── theme/                  ← MUI theme (green primary)
│       ├── context/                ← AuthContext, NotificationContext
│       ├── layouts/                ← MainLayout, AuthLayout
│       ├── routes/                 ← ProtectedRoute
│       ├── services/               ← api.js (all API calls)
│       ├── components/
│       │   ├── layout/             ← Sidebar, Topbar
│       │   ├── common/             ← StatCard, StatusChip, PageHeader
│       │   └── notifications/      ← NotificationDrawer
│       └── pages/
│           ├── auth/               ← Login, Register, ForgotPassword, ResetPassword
│           ├── dashboard/          ← DashboardPage
│           ├── environmental/      ← Dashboard, EmissionFactors, CarbonTransactions, Goals
│           ├── social/             ← CsrActivities, Participations, DiversityMetrics
│           ├── governance/         ← Policies, Audits, ComplianceIssues
│           ├── gamification/       ← Challenges, Badges, Rewards, Leaderboard
│           ├── reports/            ← ReportsPage
│           └── settings/           ← SettingsPage, ProfilePage
│
└── database/
    ├── schema.sql                  ← Full MySQL schema (27 tables)
    ├── seed.sql                    ← Sample data (users, depts, configs...)
    └── README.md                   ← This file
```

---

## 5. Prerequisites

| Tool | Version |
|---|---|
| Java JDK | 21+ |
| Maven | 3.9+ |
| Node.js | 18+ |
| npm | 9+ |
| MySQL | 8.0+ |
| Git | Any |

---

## 6. Database Setup

### Step 1 — Create the database and tables
```bash
mysql -u root -p < ecosphere/database/schema.sql
```

### Step 2 — Load seed data
```bash
mysql -u root -p < ecosphere/database/seed.sql
```

### Step 3 — Verify
```sql
USE ecosphere_db;
SHOW TABLES;
SELECT employee_id, email, role FROM users;
```

You should see **27 tables** and **10 seed users**.

---

## 7. Backend Setup

### Step 1 — Configure environment variables

Copy and edit the application config:
```bash
cd ecosphere/backend
```

Either set environment variables:
```bash
# Windows CMD
set DB_USERNAME=root
set DB_PASSWORD=yourpassword
set JWT_SECRET=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
set MAIL_HOST=smtp.gmail.com
set MAIL_USERNAME=yourmail@gmail.com
set MAIL_PASSWORD=yourapppassword
```

Or edit `src/main/resources/application.yml` directly (for dev only):
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/ecosphere_db?useSSL=false&serverTimezone=UTC
    username: root
    password: yourpassword
```

### Step 2 — Change Hibernate DDL mode

For first run set `ddl-auto: validate` in `application.yml`.
Tables are already created by `schema.sql`.

### Step 3 — Build and run
```bash
cd ecosphere/backend
mvn clean install -DskipTests
mvn spring-boot:run
```

Or run with dev profile:
```bash
mvn spring-boot:run -Dspring-boot.run.profiles=dev
```

### Step 4 — Verify

Backend runs at: **http://localhost:8080/api**

Swagger UI: **http://localhost:8080/api/swagger-ui.html**

Health check: **http://localhost:8080/api/actuator/health**

---

## 8. Frontend Setup

### Step 1 — Install dependencies
```bash
cd ecosphere/frontend
npm install
```

### Step 2 — Run dev server
```bash
npm run dev
```

Frontend runs at: **http://localhost:5173**

The Vite dev server proxies all `/api` calls to `http://localhost:8080` automatically.

### Step 3 — Production build
```bash
npm run build
```

Output is in `ecosphere/frontend/dist/`. Serve it with Nginx or copy into the Spring Boot `static/` folder.

---

## 9. Default Login Credentials

| Role | Email | Password |
|---|---|---|
| Super Admin | admin@ecosphere.com | Admin@1234 |
| ESG Manager | manager@ecosphere.com | Manager@1234 |
| HR Manager | hr@ecosphere.com | Hr@12345! |
| Employee | employee1@ecosphere.com | Emp@12345 |
| Auditor | auditor@ecosphere.com | Audit@1234 |

> **Note:** Passwords are BCrypt hashed in seed.sql with cost 12. If login fails, regenerate hashes at https://bcrypt-generator.com and update the `password_hash` column.

---

## 10. API Reference

### Authentication — `/api/auth`
| Method | Endpoint | Description | Auth |
|---|---|---|---|
| POST | `/auth/login` | Login and get JWT tokens | Public |
| POST | `/auth/register` | Register new user | Public |
| POST | `/auth/refresh-token` | Refresh access token | Public |
| POST | `/auth/logout` | Revoke refresh token | Bearer |
| POST | `/auth/forgot-password` | Send password reset email | Public |
| POST | `/auth/reset-password` | Reset password with token | Public |
| POST | `/auth/change-password` | Change password (authenticated) | Bearer |
| GET  | `/auth/me` | Get current user profile | Bearer |

### Users — `/api/users`
| Method | Endpoint | Description |
|---|---|---|
| GET | `/users` | List users (search, filter, paginate) |
| GET | `/users/{id}` | Get user by ID |
| GET | `/users/me` | Get own profile |
| PUT | `/users/{id}` | Update profile |
| PATCH | `/users/{id}/role` | Change role (Admin only) |
| PATCH | `/users/{id}/activate` | Activate user |
| PATCH | `/users/{id}/deactivate` | Deactivate user |
| DELETE | `/users/{id}` | Soft delete user |
| GET | `/users/leaderboard` | Global XP leaderboard |
| GET | `/users/leaderboard/department/{id}` | Dept XP leaderboard |

### Environmental — `/api/environmental`
| Method | Endpoint | Description |
|---|---|---|
| GET/POST/PUT/DELETE | `/emission-factors` | CRUD emission factors |
| GET/POST/PUT/DELETE | `/carbon-transactions` | CRUD carbon transactions |
| GET | `/carbon-transactions/summary` | Emissions summary by dept/date |
| GET/POST/PUT/DELETE | `/goals` | CRUD environmental goals |
| PATCH | `/goals/{id}/progress` | Update goal progress |

### Social — `/api/social`
| Method | Endpoint | Description |
|---|---|---|
| GET/POST/PUT/DELETE | `/csr-activities` | CRUD CSR activities |
| PATCH | `/csr-activities/{id}/status` | Change activity status |
| POST | `/csr-activities/{id}/join` | Join activity (with optional proof) |
| GET | `/participations` | List participations |
| PATCH | `/participations/{id}/approve` | Approve or reject participation |
| GET/POST/PUT/DELETE | `/diversity-metrics` | CRUD diversity metrics |

### Governance — `/api/governance`
| Method | Endpoint | Description |
|---|---|---|
| GET/POST/PUT/DELETE | `/policies` | CRUD ESG policies |
| POST | `/policies/{id}/acknowledge` | Acknowledge a policy |
| GET | `/policies/{id}/acknowledgements` | List all acknowledgements |
| GET | `/my-acknowledgements` | My acknowledgement history |
| GET/POST/PUT/DELETE | `/audits` | CRUD audits |
| GET/POST/PUT/DELETE | `/compliance-issues` | CRUD compliance issues |

### Gamification — `/api/gamification`
| Method | Endpoint | Description |
|---|---|---|
| GET/POST/PUT/DELETE | `/challenges` | CRUD challenges |
| PATCH | `/challenges/{id}/status` | Transition challenge status |
| POST | `/challenges/{id}/join` | Join challenge (with optional proof) |
| GET | `/challenge-participations` | List challenge participations |
| PATCH | `/challenge-participations/{id}/approve` | Approve/reject submission |
| GET/POST/PUT/DELETE | `/badges` | CRUD badges |
| GET | `/my-badges` | My earned badges |
| POST | `/employees/{empId}/badges/{badgeId}/award` | Manually award badge |
| GET/POST/PUT/DELETE | `/rewards` | CRUD rewards catalog |
| POST | `/rewards/{id}/redeem` | Redeem reward with points |
| GET | `/redemptions` | List redemptions |
| PATCH | `/redemptions/{id}/fulfill` | Mark redemption fulfilled |

### Dashboard — `/api/dashboard`
| Method | Endpoint | Description |
|---|---|---|
| GET | `/overview` | Platform-wide KPI stats |
| GET | `/environmental` | Emissions trend data |
| GET | `/department-scores` | Dept ESG score rankings |

### Notifications — `/api/notifications`
| Method | Endpoint | Description |
|---|---|---|
| GET | `/notifications` | My notifications (paginated) |
| GET | `/notifications/unread-count` | Unread count badge |
| PATCH | `/notifications/{id}/read` | Mark one as read |
| PATCH | `/notifications/read-all` | Mark all as read |
| DELETE | `/notifications/{id}` | Delete notification |
| GET/PUT | `/notifications/settings` | Get/update notification settings |

### Reports — `/api/reports`
| Method | Endpoint | Description |
|---|---|---|
| GET | `/reports/environmental/excel` | Environmental Excel report |
| GET | `/reports/environmental/csv` | Environmental CSV report |
| GET | `/reports/department-scores/excel` | Dept scores Excel report |
| GET | `/reports/leaderboard/csv` | XP leaderboard CSV |

### Settings — `/api/settings`
| Method | Endpoint | Description |
|---|---|---|
| GET/POST/PUT/DELETE | `/settings/departments` | CRUD departments |
| GET | `/settings/departments/all` | Flat list for dropdowns |
| GET/POST/PUT/DELETE | `/settings/categories` | CRUD categories |
| GET | `/settings/esg-config` | Get all ESG configuration |
| PUT | `/settings/esg-config/{key}` | Update a config value |

---

## 11. User Roles & Permissions

| Role | Description | Key Permissions |
|---|---|---|
| `SUPER_ADMIN` | Full platform access | Everything |
| `ADMIN` | Platform administration | All CRUD, user management |
| `ESG_MANAGER` | ESG module owner | Create/manage all ESG data |
| `HR_MANAGER` | Social module owner | CSR activities, diversity, participations |
| `EMPLOYEE` | Regular user | Join challenges/CSR, view own data |
| `AUDITOR` | Read + audit access | View all, create audits and compliance issues |

---

## 12. Core Business Rules

| Rule | Behaviour |
|---|---|
| **Badge Auto-Award** | When `gamification.badge_auto_award = true`, badges are awarded automatically the moment an employee's XP / challenge count / CSR count satisfies the badge's unlock rule |
| **Evidence Requirement** | When `gamification.evidence_required = true`, CSR/challenge submissions cannot be approved without an attached proof file |
| **Reward Redemption** | Redeeming a reward deducts `pointsRequired` from `redeemable_points`. Fails if stock = 0 or insufficient points |
| **Auto Emission Calculation** | When `carbon.auto_calculation = true`, emission value = `quantity × emission_factor.factor_value` |
| **Compliance Overdue Flagging** | Scheduler runs every Monday 08:00. Issues past `due_date` and still OPEN/IN_PROGRESS are flagged OVERDUE and owner is notified |
| **Policy Reminder** | Scheduler runs daily 09:00. PENDING acknowledgements trigger email/in-app reminder to the employee |
| **Challenge Lifecycle** | DRAFT → ACTIVE → UNDER_REVIEW → COMPLETED (or ARCHIVED at any point) |
| **XP & Points** | On approved challenge: `xpPoints += xpReward`, `redeemablePoints += xpReward`. On approved CSR: same using `pointsReward` |

---

## 13. Module Overview

### Environmental
Track carbon emissions from Purchase, Manufacturing, Expenses and Fleet operations. Set sustainability goals with progress tracking. Configure emission factors per source type.

### Social
Organise CSR activities, manage employee participation with approval workflow. Track gender and workforce diversity metrics by department and period.

### Governance
Manage ESG policies with acknowledgement tracking. Run audits and track compliance issues with owner assignment, due dates and overdue flagging.

### Gamification
Create sustainability challenges with full lifecycle management. Auto-award badges based on XP/challenge/CSR milestones. Employees redeem earned points from the rewards catalog. Real-time XP leaderboard.

### Reports
Export Environmental (Carbon Transactions), Department ESG Scores and XP Leaderboard as Excel (.xlsx) or CSV. Filter by department, date range.

### Notifications
In-app and email notifications for: badge unlocks, CSR/challenge approvals, policy reminders, compliance issue assignments. Each user can configure their notification preferences.

---

## 14. Environment Variables

| Variable | Default | Description |
|---|---|---|
| `DB_USERNAME` | root | MySQL username |
| `DB_PASSWORD` | root | MySQL password |
| `JWT_SECRET` | (base64 key) | 256-bit secret for JWT signing |
| `MAIL_HOST` | smtp.gmail.com | SMTP mail server |
| `MAIL_PORT` | 587 | SMTP port |
| `MAIL_USERNAME` | — | Sender email address |
| `MAIL_PASSWORD` | — | Email app password |
| `APP_BASE_URL` | http://localhost:8080 | Backend base URL |
| `FRONTEND_URL` | http://localhost:5173 | Frontend URL (for email links) |
| `UPLOAD_DIR` | ./uploads | File upload directory |

---

## 15. Running in Production

### Backend — JAR deployment
```bash
cd ecosphere/backend
mvn clean package -DskipTests
java -jar target/ecosphere-backend-1.0.0.jar \
  --spring.profiles.active=prod \
  --DB_USERNAME=prod_user \
  --DB_PASSWORD=strong_password \
  --JWT_SECRET=your_256bit_base64_secret
```

### Frontend — Nginx
```bash
cd ecosphere/frontend
npm run build
# Copy dist/ to Nginx web root
```

Sample Nginx config:
```nginx
server {
    listen 80;
    server_name ecosphere.yourcompany.com;

    root /var/www/ecosphere/dist;
    index index.html;

    location / {
        try_files $uri $uri/ /index.html;
    }

    location /api {
        proxy_pass http://localhost:8080;
        proxy_set_header Host $host;
        proxy_set_header X-Real-IP $remote_addr;
    }
}
```

---

## Quick Start (TL;DR)

```bash
# 1. Database
mysql -u root -p < ecosphere/database/schema.sql
mysql -u root -p < ecosphere/database/seed.sql

# 2. Backend
cd ecosphere/backend
mvn spring-boot:run

# 3. Frontend (new terminal)
cd ecosphere/frontend
npm install
npm run dev

# 4. Open browser
#    App:     http://localhost:5173
#    Swagger: http://localhost:8080/api/swagger-ui.html
#    Login:   admin@ecosphere.com / Admin@1234
```

---

*EcoSphere v1.0.0 — Built with Java 21 + Spring Boot 3 + React 18 + MySQL 8*
