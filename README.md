# doctor-appointment-booking
Secure Doctor Appointment Booking System using Java Spring Boot and PostgreSQL

## 1. Project Title and Overview

### Doctor Appointment Booking System

The Doctor Appointment Booking System is a web-based application developed using Java Spring Boot, Spring Security, Thymeleaf and PostgreSQL.

The primary purpose of this application is to simplify the process of booking and managing doctor appointments. Patients can register, log in, view available doctors and book appointments. Doctors can access their dashboards and manage appointments, while administrators can manage the application.

The project focuses on developing a secure web application by implementing authentication, role-based access control, password encryption, input validation and protection against common web application vulnerabilities.

### Technology Stack

- Programming Language: Java 21
- Backend Framework: Spring Boot
- Frontend: HTML, CSS, Thymeleaf
- Database: PostgreSQL
- ORM: Spring Data JPA / Hibernate
- Security: Spring Security
- Build Tool: Maven
- Development Environment: Visual Studio Code
- Version Control: Git and GitHub
- Testing Tool: Postman

---

## 2. Features and Security Objectives

### Main Features

**User Registration**

- New users can create accounts.
- User details are stored in the PostgreSQL database.
- Newly registered users are assigned the patient role.

**User Login**

- Registered users can log in using their credentials.
- Spring Security authenticates users against stored database records.
- Users are redirected to their respective dashboards based on their roles.

**Patient Dashboard**

- Patients can access their dashboard.
- View available doctors.
- Book appointments.
- View their appointment history.

**Doctor Dashboard**

- Doctors can access their dashboard.
- View and manage appointments associated with their doctor profile.

**Admin Dashboard**

- Administrators have access to administrative functionality.
- Manage application users and doctor information, subject to implemented features.

**Doctor Search and Appointment Booking**

- Patients can browse available doctors.
- Patients can submit appointment booking requests.
- Appointment information is stored in PostgreSQL.

### Security Objectives

The application aims to address the following security concerns:

- Secure password storage using BCrypt hashing.
- Authentication using Spring Security.
- Role-based access control for patients, doctors and administrators.
- Protection of restricted application pages.
- CSRF protection for state-changing requests.
- Input validation to prevent invalid or unexpected data.
- Protection against SQL injection through parameterized database operations.
- Secure session handling and logout.
- Prevention of unauthorized access to other users' information.

Security controls should be verified before reporting them as successfully implemented.

---

## 3. Project Structure

The project follows a layered architecture to separate application responsibilities.

### Repository Structure

```text
doctor-appointment-booking/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── Sathya/
│   │   │       └── doc_appointment_booking/
│   │   │           │
│   │   │           ├── config/
│   │   │           │   └── SecurityConfig.java
│   │   │           │   └── DataInitializer.java
│   │   │           │
│   │   │           ├── controller/
│   │   │           │   ├── AuthControl.java
│   │   │           │   ├── DoctorControl.java
│   │   │           │   └── PatientController.java
│   │   │           │
│   │   │           ├── entity/
│   │   │           │   ├── AppUser.java
│   │   │           │   ├── Doctor.java
│   │   │           │   └── Appointment.java
│   │   │           │
│   │   │           ├── repository/
│   │   │           │   ├── AppUserRepo.java
│   │   │           │   ├── DoctorRepo.java
│   │   │           │   └── AppointmentRepo.java
│   │   │           │
│   │   │           ├── service/
│   │   │           │   ├── CustomerUserService.java
│   │   │           │   ├── RegistrationService.java
│   │   │           │   └── AppointmentService.java
│   │   │           │
│   │   │           └── DocAppointmentBookingApplication.java
│   │   │
│   │   └── resources/
│   │       ├── templates/
│   │       │   ├── home.html
│   │       │   ├── login.html
│   │       │   ├── register.html
│   │       │   ├── patient-dashboard.html
│   │       │   ├── doctor-dashboard.html
│   │       │   ├── admin-dashboard.html
│   │       │   ├── doctors.html
│   │       │   ├── book-appointment.html
│   │       │   └── appointments.html
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```


### Folder and File Descriptions

**config/**

- Contains application configuration classes.
- SecurityConfig.java defines Spring Security authentication, authorization and security-related settings.

**controller/**

- Handles HTTP requests and application navigation.
- Connects frontend pages with service-layer functionality.

**entity/**

- Contains JPA entity classes representing database tables.
- AppUser.java represents application users.
- Doctor.java represents doctor profiles.
- Appointment.java represents appointment records.

**repository/**

- Contains Spring Data JPA repository interfaces.
- Provides database access operations.

**service/**

- Contains business logic.
- CustomerUserService.java loads user details for authentication.
- RegistrationService.java handles user registration.
- AppointmentService.java handles appointment-related operations.

**templates/**

- Contains Thymeleaf HTML pages displayed to users.

**application.properties**

- Contains application configuration, database connection settings and Hibernate configuration.

**pom.xml**

- Defines Maven dependencies and project build configuration.

---

## 4. Setup and Installation Instructions

### Prerequisites

Install the following software:

1. Java Development Kit (JDK) 21.
2. PostgreSQL.
3. Visual Studio Code or another Java IDE.
4. Git.
5. Maven (the project includes Maven Wrapper).

### Step 1: Clone the Repository

Open a terminal and execute:

```bash
git clone https://github.com/sathyanaray/doctor-appointment-booking.git
```

Navigate into the project directory:

```bash
cd doctor-appointment-booking
```

### Step 2: Create the PostgreSQL Database

Open PostgreSQL and execute:

```sql
CREATE DATABASE doctor_appointment_db;
```

### Step 3: Configure Database Connection

Open:`src/main/resources/application.properties`

PostgreSQL was used as the database for the Doctor Appointment Booking System.

The database was created using pgAdmin, and the application was connected to PostgreSQL using Spring Boot and Spring Data JPA.

Hibernate was used to manage database tables and perform database operations.

The database connection was tested by running the application and verifying that data could be stored and retrieved successfully.


### Step 4: Install Dependencies
The project dependencies were selected and configured using Spring Initializr.

- Spring Web
- Spring Security
- Spring Data JPA
- PostgreSQL Driver
- Thymeleaf
- Validation
- Spring Boot DevTools

### Step 5: Run the Application

On Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

### Step 6: Access the Application

Open a browser and navigate to:

```text
http://localhost:8080/
```
The application homepage should be displayed.

---

## 5. Usage Guidelines

### Patient Registration

1. Open the application homepage.
2. Navigate to the registration page.
3. Enter the required registration details.
4. Submit the registration form.
5. The account is saved in the database with the patient role.

### User Login

1. Navigate to the login page.
2. Enter the registered username and password.
3. Submit the login form.
4. Spring Security authenticates the user.
5. The user is redirected according to their assigned role.

### Patient Activities

1. Log in using a patient account.
2. Access the patient dashboard.
3. Navigate to the doctors page.
4. Browse available doctors.
5. Select a doctor and open the booking page.
6. Enter the appointment details.
7. Submit the booking request.
8. View appointment information through the appointments page.

### Doctor Activities

1. Log in using an account assigned the doctor role.
2. Access the doctor dashboard.
3. View appointments associated with the doctor profile.
4. Use the available appointment management functionality.

A doctor account must have a corresponding doctor profile linked to the user account.

### Administrator Activities

1. Log in using an administrator account.
2. Access the admin dashboard.
3. Use the available administrative functionality.

### Logout

Users can log out through the logout option. The application should invalidate the authenticated session.

---


## 6. Security Features and Improvements

Security is an important part of the Doctor Appointment Booking System. The application uses Spring Security, BCrypt password hashing, CSRF protection, input validation, session management and role-based access control to protect user accounts and appointment information.

### Authentication and Authorization

Spring Security is used to manage user authentication and authorization.

The application supports three user roles:

- `ROLE_PATIENT`
- `ROLE_DOCTOR`
- `ROLE_ADMIN`

Each role has specific permissions:

- **Patient:** Can view available doctors, book appointments, view their own appointments and cancel their own bookings.
- **Doctor:** Can access the doctor dashboard and view appointments associated with their doctor profile.
- **Admin:** Can access the administration dashboard and view registered users, doctor information and appointment records.

Role-based restrictions are configured to prevent users from accessing pages and resources outside their assigned permissions.

### Password Security

BCrypt password hashing is implemented using Spring Security's `BCryptPasswordEncoder`.

Security measures include:

- Passwords are hashed before being stored in PostgreSQL.
- Plain-text passwords are not stored in the database.
- Passwords are verified using the password encoder during authentication.
- Passwords are not displayed in application dashboards.

This helps protect user credentials if database records are exposed.

### SQL Injection Prevention

Spring Data JPA and repository methods are used for database operations.

Security measures include:

- Parameterized queries are used for database lookups.
- User input is handled through repository and JPA operations rather than direct SQL string concatenation.
- Input validation is applied before processing user-submitted information.

These practices help prevent malicious input from being interpreted as executable SQL commands.

### Cross-Site Request Forgery (CSRF) Protection

Spring Security CSRF protection is enabled to help prevent unauthorized state-changing requests.

Security measures include:

- CSRF tokens are required for protected POST requests.
- Invalid or missing CSRF tokens are rejected.
- Thymeleaf forms integrate with Spring Security CSRF protection.

This helps prevent attackers from submitting unauthorized requests using an authenticated user's session.

### Cross-Site Scripting (XSS) Protection

Thymeleaf's automatic HTML escaping is used when displaying user-provided data.

Security measures include:

- `th:text` is used to display user-controlled content safely.
- Unescaped rendering using `th:utext` should not be used with untrusted input.
- User-provided values are displayed as text rather than executable HTML or JavaScript.
- Content Security Policy (CSP) can provide an additional layer of browser-side protection.

Stored XSS testing is performed using a JavaScript payload in a test username to verify that the payload is not executed when displayed in the Admin dashboard.

### Session Management

Spring Security manages authenticated user sessions.

Security measures include:

- Authentication is maintained through server-managed sessions.
- Logout invalidates the HTTP session.
- Authentication information is cleared during logout.
- The `JSESSIONID` cookie is deleted during logout.
- Protected pages require an authenticated session.

These controls help prevent unauthorized reuse of logged-out sessions.

### Account Lockout Protection

The application implements failed-login attempt tracking to help prevent repeated password-guessing attempts.

Security measures include:

- Failed authentication attempts are tracked.
- The number of failed attempts is stored against the user account.
- An account is temporarily locked after five failed login attempts.
- The default lockout duration is 15 minutes.
- Successful authentication resets the failed-attempt counter and lockout information.

### Input Validation

User-submitted information is validated before processing.

Validation includes:

- Required field validation.
- Username and email validation.
- Duplicate username and email checks during registration.
- Minimum password length validation.
- Appointment date and time validation.
- Prevention of duplicate doctor bookings for the same date and time.

Invalid input is rejected with appropriate validation messages.

### Role-Based Access Control

Protected application routes are restricted according to user roles.

Examples include:

- `/admin/**` – Accessible only to administrators.
- `/doctor/**` – Accessible only to doctors.
- `/patient/**` – Accessible only to patients.
- `/appointments/**` – Restricted to authorized patient operations.

This prevents unauthorized users from accessing protected application functionality.

### Insecure Direct Object Reference (IDOR) Prevention

Appointment ownership validation is implemented to prevent patients from accessing or modifying another patient's appointment records.

Security measures include:

- Appointment ownership is checked before cancellation.
- Patients cannot cancel appointments belonging to other patients.
- Appointment records are retrieved using ownership-aware checks.
- Unauthorized access attempts are rejected without modifying the original appointment.

### Database Security and Integrity

PostgreSQL is used to store application data.

Security and integrity measures include:

- Passwords are stored as BCrypt hashes.
- JPA entity relationships maintain associations between patients, doctors and appointments.
- Database constraints help maintain data integrity.
- Flyway manages database schema migrations.
- Hibernate schema validation is used to verify database structure.

### HTTPS and Secure Communication

HTTPS is configured to encrypt communication between the browser and the application.

The application uses SSL/TLS configuration through Spring Boot.

HTTPS helps protect credentials, session cookies and other information transmitted between the client and server.

A trusted certificate should be used in the deployed environment.

---

## 7. Security Testing

Security testing is performed to verify that the implemented controls work as expected.

The following security scenarios are covered:

| Test Case | Testing Objective |
|---|---|
| Authentication Testing | Verify valid and invalid login attempts. |
| Password Hashing | Verify passwords are stored as BCrypt hashes. |
| Account Lockout | Verify temporary account locking after repeated failed logins. |
| Role-Based Access Testing | Verify patients, doctors and admins cannot access unauthorized pages. |
| CSRF Testing | Verify requests without valid CSRF tokens are rejected. |
| Session Management Testing | Verify logout invalidates the authenticated session. |
| SQL Injection Testing | Verify malicious SQL input cannot bypass authentication or manipulate database queries. |
| Stored XSS Testing | Verify JavaScript payloads are displayed as text rather than executed. |
| IDOR Testing | Verify patients cannot access or modify another patient's appointments. |
| Input Validation Testing | Verify invalid and missing input is rejected. |
| Appointment Ownership Testing | Verify appointment operations are restricted to the appropriate patient. |

Security testing is performed using browser-based testing, Postman requests and PostgreSQL database verification.

---

## 8. Contributions and References

### Technologies and Frameworks

The application uses the following open-source technologies and frameworks:

- Java: https://www.oracle.com/java/
- Spring Boot: https://spring.io/projects/spring-boot
- Spring Security: https://spring.io/projects/spring-security
- Spring Data JPA: https://spring.io/projects/spring-data-jpa
- Thymeleaf: https://www.thymeleaf.org/
- PostgreSQL: https://www.postgresql.org/
- Hibernate ORM: https://hibernate.org/orm/
- Maven: https://maven.apache.org/
- OWASP: https://owasp.org/

### Security References

- OWASP Top 10: https://owasp.org/www-project-top-ten/
- OWASP Web Security Testing Guide: https://owasp.org/www-project-web-security-testing-guide/
- Spring Security Reference: https://docs.spring.io/spring-security/reference/
- OWASP Cheat Sheet Series: https://cheatsheetseries.owasp.org/
