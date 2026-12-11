# dental_management_backend
A Dental Management System backend built using Java 21, Spring Boot, Spring Security, JWT Authentication, Spring Data JPA, Hibernate, and MySQL. Features include patient registration, role-based authentication, doctor and availability management, appointment booking, and appointment tracking.
# Dental Management System - Backend

A RESTful backend application for managing dental clinic operations, including patient registration, doctor management, availability scheduling, and appointment booking.

## Technology Stack

- **Language:** Java 21
- **Framework:** Spring Boot
- **Security:** Spring Security, JWT Authentication
- **ORM:** Hibernate
- **Persistence:** Spring Data JPA
- **Database:** MySQL
- **Build Tool:** Maven
- **Architecture:** RESTful APIs

## Features

### Authentication and Authorization
- Patient registration and login.
- Admin authentication.
- JWT-based authentication.
- Role-based access control using ADMIN and PATIENT roles.
- Password encryption using BCrypt.

### Doctor Management
- Add, view, update, and delete doctor records.
- Manage doctor specializations and qualifications.

### Patient Management
- Patient registration and profile management.
- Store patient details securely.

### Doctor Availability
- Configure doctor availability by day and time.
- Define appointment slot durations.

### Appointment Management
- Book appointments with doctors.
- Check doctor availability before booking.
- Prevent duplicate and overlapping appointments.
- View appointment details and history.
- Cancel and complete appointments.

## Project Structure

```text
dental-management/
├── src/
│   ├── main/
│   │   ├── java/com/example/dental_management/
│   │   │   ├── config/
│   │   │   ├── controller/
│   │   │   ├── dto/
│   │   │   ├── entity/
│   │   │   ├── exception/
│   │   │   ├── repository/
│   │   │   └── service/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
├── mvnw
├── mvnw.cmd
└── README.md
```

## Database Configuration

1. Install and start MySQL.
2. Create a database named `dental_management`.
3. Configure your database connection in `application.properties`.
4. Supply database credentials through environment variables.

## Environment Variables

Configure the following environment variables before running the application:

| Variable | Purpose |
|---|---|
| DB_USERNAME | MySQL username |
| DB_PASSWORD | MySQL password |
| JWT_SECRET | Base64-encoded JWT signing secret |
| ADMIN_EMAIL | Initial admin email |
| ADMIN_PASSWORD | Initial admin password |

Never commit actual credentials or JWT secrets to GitHub.

## Running the Application

### Prerequisites
- Java 21
- MySQL
- Maven

### Steps

1. Clone the repository:

```bash
git clone https://github.com/Ayush-Ingrulkar/dental_management_backend.git
```

2. Navigate to the project:

```bash
cd dental_management
```

3. Configure your database and environment variables.

4. Run the application using Maven:

```bash
./mvnw spring-boot:run
```

On Windows:

```bash
mvnw.cmd spring-boot:run
```

The application runs at:

```text
http://localhost:8082
```

## API Modules

| Module | Base Endpoint |
|---|---|
| Authentication | `/api/auth` |
| Doctors | `/api/doctors` |
| Patients | `/api/patients` |
| Availability | `/api/availability` |
| Appointments | `/api/appointments` |

## Future Enhancements

- React-based frontend integration.
- Improved appointment notifications.
- Enhanced reporting and dashboard features.
- Additional automated testing.

## Author

**Ayush Hemant Ingrulkar**

GitHub: https://github.com/Ayush-Ingrulkar
