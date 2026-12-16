# Human Resource Management System (HRMS)

A full-stack Human Resource Management System developed using **Java, Spring Boot, Spring Security, JWT, React, and MySQL**.

HRMS is designed to simplify and centralize common human resource operations, including employee records, attendance tracking, leave management, payroll processing, performance reviews, and recruitment.

---

## Table of Contents

1. [Project Overview](#project-overview)
2. [Project Objectives](#project-objectives)
3. [Technology Stack](#technology-stack)
4. [Core Features](#core-features)
5. [Project Architecture](#project-architecture)
6. [Project Structure](#project-structure)
7. [Database Configuration](#database-configuration)
8. [Installation and Setup](#installation-and-setup)
9. [Running the Application](#running-the-application)
10. [API Modules](#api-modules)
11. [Authentication and Security](#authentication-and-security)
12. [Application Screens](#application-screens)
13. [Future Enhancements](#future-enhancements)
14. [Troubleshooting](#troubleshooting)
15. [Author](#author)

---

## Project Overview

The Human Resource Management System (HRMS) is a web-based application that helps organizations manage essential HR activities through a centralized platform.

The application follows a client-server architecture:

- The React frontend provides an interactive user interface.
- The Spring Boot backend handles business logic and REST API requests.
- MySQL stores application data.
- Spring Security and JWT provide authentication and secure API access.

The project is developed as a full-stack application with separate frontend and backend modules.

## Project Objectives

- Centralize employee information.
- Simplify attendance tracking.
- Manage employee leave applications.
- Maintain payroll records.
- Track employee performance.
- Manage recruitment activities.
- Provide an overview of HR operations through a dashboard.
- Implement secure authentication for application users.

---

## Technology Stack

### Backend

| Technology | Purpose |
|---|---|
| Java 25 | Backend programming language |
| Spring Boot | Backend application framework |
| Spring Web | REST API development |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| Spring Security | Application security |
| JWT | Token-based authentication |
| BCrypt | Password hashing |
| MySQL | Relational database |
| Maven | Dependency management and build tool |

### Frontend

| Technology | Purpose |
|---|---|
| React | User interface development |
| Vite | Frontend development server and build tool |
| JavaScript | Application logic |
| Axios | HTTP requests |
| React Router | Client-side navigation |
| CSS | Styling and responsive layouts |

### Development Tools

- IntelliJ IDEA
- MySQL Server
- Git
- GitHub
- Visual Studio Code (optional)

---

## Core Features

### 1. Authentication and User Management

- User registration.
- User login.
- JWT-based authentication.
- Password encryption using BCrypt.
- Protected application routes.
- Secure access to authenticated APIs.

### 2. Employee Management

- Add new employees.
- View employee records.
- Update employee information.
- Delete employee records.
- Search employees.
- Maintain employee codes and employment status.
- Store contact, department, designation, and joining-date information.

### 3. Department Management

- Create departments.
- View department information.
- Update department details.
- Delete departments.
- Maintain department descriptions and manager information.

### 4. Attendance Management

- Employee check-in.
- Employee check-out.
- Record attendance dates and times.
- Track attendance status.
- Calculate working minutes.
- View attendance records.
- View attendance by employee and date.

### 5. Leave Management

- Apply for employee leave.
- Select leave types:
  - Casual Leave
  - Sick Leave
  - Earned Leave
- Specify leave start and end dates.
- View leave applications.
- Approve leave applications.
- Reject leave applications.
- Maintain leave remarks and application status.

### 6. Payroll Management

- Create employee payroll records.
- Enter basic salary.
- Add allowances.
- Apply deductions.
- Automatically calculate net salary.
- View payroll history.
- Track pending and paid payroll records.
- Record payment dates.

**Net Salary Calculation:**

`Net Salary = Basic Salary + Allowances - Deductions`

### 7. Performance Management

- Create employee performance reviews.
- Record reviewer information.
- Maintain review periods.
- Assign performance ratings.
- Record employee strengths.
- Identify areas for improvement.
- Store performance feedback.
- View employee performance history.

Performance ratings include:

- EXCELLENT
- GOOD
- AVERAGE
- NEEDS_IMPROVEMENT
- POOR

### 8. Recruitment Management

Recruitment is divided into four major areas.

**Job Openings**
- Create job openings.
- Manage job descriptions.
- Specify departments and locations.
- Define vacancies and salary ranges.
- Track job status and application deadlines.

**Candidate Management**
- Add candidate details.
- Maintain contact information.
- Store resume URLs.
- Record skills and experience.
- Maintain educational qualifications.

**Job Applications**
- Apply candidates to job openings.
- View application records.
- Track application status.
- Update application remarks.
- Prevent duplicate applications.

**Interview Management**
- Schedule interviews.
- Assign interviewers.
- Specify interview dates and types.
- Store meeting links.
- Record interview feedback.
- Maintain interview ratings and status.

### 9. Dashboard and Reports

The dashboard provides an overview of important HR information, including:

- Total employees.
- Active and inactive employees.
- Total departments.
- Attendance statistics.
- Present and absent employees.
- Pending and approved leaves.
- Payroll statistics.
- Open job openings.
- Total candidates.
- Total applications.
- Upcoming interviews.

---

## Project Architecture

The application follows a layered backend architecture.

```text
                 HRMS APPLICATION
                        |
             +----------+----------+
             |                     |
        React Frontend        Spring Boot Backend
             |                     |
        Axios Requests        REST Controllers
             |                     |
        React Router           Service Layer
             |                     |
         User Interface       Repository Layer
                                   |
                              Spring Data JPA
                                   |
                               Hibernate
                                   |
                                MySQL
```

### Backend Layers

| Layer | Responsibility |
|---|---|
| Controller | Handles incoming REST API requests |
| Service | Implements business logic |
| Repository | Performs database operations |
| Entity | Represents database tables |
| DTO | Transfers request and response data |
| Security | Handles authentication and authorization |
| Config | Contains application configuration |

---

## Project Structure

The frontend and backend are maintained as separate applications inside the same repository.

```text
HRMS-Project/
│
├── human-resource-management-system/
│   │
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── com/proj/human_resource_management_system/
│   │       │       ├── config/
│   │       │       ├── controller/
│   │       │       ├── dto/
│   │       │       ├── entity/
│   │       │       ├── enums/
│   │       │       ├── repository/
│   │       │       ├── security/
│   │       │       └── service/
│   │       │
│   │       └── resources/
│   │           └── application.properties
│   │
│   ├── pom.xml
│   └── mvnw
│
├── human-resource-management-frontend/
│   │
│   ├── src/
│   │   ├── api/
│   │   ├── components/
│   │   ├── context/
│   │   ├── pages/
│   │   ├── App.jsx
│   │   ├── App.css
│   │   └── main.jsx
│   │
│   ├── public/
│   ├── package.json
│   └── vite.config.js
│
├── .gitignore
└── README.md
```

---

## Database Configuration

The application uses MySQL as its relational database.

### Step 1: Create the database

Open MySQL and execute:

```sql
CREATE DATABASE hrms_db;
```

### Step 2: Configure application properties

Open:

`human-resource-management-system/src/main/resources/application.properties`

Configure the following properties:

```properties
spring.application.name=human-resource-management-system

server.port=8082

spring.datasource.url=jdbc:mysql://localhost:3306/hrms_db
spring.datasource.username=${DB_USERNAME:root}
spring.datasource.password=${DB_PASSWORD}

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.open-in-view=false

jwt.secret=${JWT_SECRET}
```

Set the environment variables before starting the backend.

For local macOS development, you can use:

```bash
export DB_USERNAME=root
export DB_PASSWORD=your_mysql_password
export JWT_SECRET=your_base64_encoded_secret
```

Use a secure JWT secret of sufficient length. Never commit real credentials or secrets to GitHub.

---

## Installation and Setup

### Prerequisites

Install the following software:

- Java Development Kit 25
- MySQL 8 or compatible version
- Node.js and npm
- IntelliJ IDEA
- Git

Verify installations:

```bash
java -version
```

```bash
node -v
```

```bash
npm -v
```

```bash
git --version
```

### Step 1: Clone the repository

```bash
git clone https://github.com/YOUR_USERNAME/HRMS-Project.git
```

Replace `YOUR_USERNAME` with your GitHub username.

### Step 2: Navigate to the project

```bash
cd HRMS-Project
```

### Step 3: Configure the database

Create the `hrms_db` database and configure the backend environment variables as described above.

### Step 4: Install frontend dependencies

```bash
cd human-resource-management-frontend
npm install
```

---

## Running the Application

The backend and frontend must run separately.

### Start the Backend

Open a terminal:

```bash
cd human-resource-management-system
./mvnw spring-boot:run
```

The backend will start at:

`http://localhost:8082`

### Start the Frontend

Open another terminal:

```bash
cd human-resource-management-frontend
npm run dev
```

The frontend will start at:

`http://localhost:5173`

Open the frontend URL in your browser to access HRMS.

---

## API Modules

The backend exposes REST APIs under the `/api` base path.

| Module | Base Endpoint | Operations |
|---|---|---|
| Authentication | `/api/auth` | Register, Login |
| Employees | `/api/employees` | Create, Read, Update, Delete, Search |
| Departments | `/api/departments` | Create, Read, Update, Delete |
| Attendance | `/api/attendance` | Check-in, Check-out, View |
| Leaves | `/api/leaves` | Apply, View, Approve, Reject |
| Payroll | `/api/payroll` | Create, View, Mark Paid |
| Performance | `/api/performance-reviews` | Create, View |
| Jobs | `/api/jobs` | Create, View, Update, Delete, Search |
| Candidates | `/api/candidates` | Create, View, Update, Delete |
| Applications | `/api/job-applications` | Apply, View, Update Status, Delete |
| Interviews | `/api/interviews` | Schedule, View, Update, Delete |
| Dashboard | `/api/dashboard` | Dashboard Summary |

Most application endpoints require a valid JWT access token.

---

## Authentication and Security

The application uses Spring Security and JSON Web Tokens (JWT).

Authentication flow:

1. A user registers or logs in.
2. The backend validates the credentials.
3. Passwords are stored using BCrypt hashing.
4. The backend generates a JWT token after successful login.
5. The frontend stores the authentication information.
6. Axios attaches the JWT token to authenticated API requests.
7. Spring Security validates the token before granting access.

The application includes the following roles:

- ADMIN
- HR
- EMPLOYEE

Public registration assigns the EMPLOYEE role by default.

**Security recommendations:**

- Never upload database passwords.
- Never commit JWT secrets.
- Keep environment files out of Git.
- Use HTTPS when deploying.
- Use production-grade database credentials.
- Review endpoint authorization before deploying publicly.

---

## Application Screens

Add screenshots of your application here as the project develops.

Suggested screenshots:

| Screenshot | Description |
|---|---|
| Login | User authentication page |
| Registration | New user registration |
| Dashboard | HRMS overview |
| Employees | Employee records |
| Departments | Department management |
| Attendance | Attendance tracking |
| Leave Management | Leave applications |
| Payroll | Salary records |
| Performance | Employee reviews |
| Recruitment | Jobs, candidates, applications and interviews |

To display a screenshot stored in your repository:

```markdown
![HRMS Dashboard](screenshots/dashboard.png)
```

---

## Future Enhancements

Potential improvements for future versions:

- Email notifications.
- Employee self-service portal.
- Advanced role-based permissions.
- Automated payroll processing.
- PDF salary slip generation.
- Attendance reports and exports.
- Recruitment analytics.
- Advanced reporting and charts.
- Cloud deployment.
- Docker containerization.
- Automated testing and CI/CD pipelines.

---

## Troubleshooting

### Backend does not start

- Verify Java is installed.
- Check MySQL is running.
- Verify the database exists.
- Check database credentials and environment variables.
- Review the Spring Boot console logs.

### Frontend does not start

Install dependencies again:

```bash
npm install
```

Then run:

```bash
npm run dev
```

### API connection errors

- Ensure the backend is running on port `8082`.
- Ensure the frontend uses the correct API base URL.
- Check CORS configuration.
- Log in again if the stored JWT token is expired or invalid.

---

## Author

**Prajjwal Singh**

GitHub: [@prajjwals2023](https://github.com/prajjwals2023)

Project: Human Resource Management System

---

## License

This project is developed for learning, portfolio development, and demonstration purposes.

If you intend to distribute or reuse it, consider adding an explicit open-source license.

---

**If you find this project useful, consider giving the repository a star!**
