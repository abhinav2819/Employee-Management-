# Employee Management System

A Spring Boot-based Employee Management application for managing employee records.

## Overview

This is a Spring Boot 3.4.5 application that provides basic CRUD (Create, Read, Update, Delete) operations for managing employee data. The application uses MySQL as the database backend and Thymeleaf for server-side rendering.

## Tech Stack

- **Framework**: Spring Boot 3.4.5
- **Language**: Java 17
- **Database**: MySQL
- **ORM**: Spring Data JPA (Hibernate)
- **Templating**: Thymeleaf
- **Security**: Spring Security
- **Build Tool**: Maven

## Project Structure

```
EMPLOYEE_MANAGEMENT/
├── src/
│   ├── main/
│   │   ├── java/com/abhinav/EMPLOYEE_MANAGEMENT/
│   │   │   ├── EmployeeManagementApplication.java  # Main Spring Boot Application
│   │   │   ├── controler/
│   │   │   │   └── HomeController.java              # Controller for handling requests
│   │   │   ├── entity/
│   │   │   │   └── Employee.java                    # Employee entity model
│   │   │   ├── repository/
│   │   │   │   └── Employee_repo.java              # JPA Repository for Employee
│   │   │   └── service/
│   │   │       └── Employee_services.java          # Business logic service
│   │   └── resources/
│   │       └── application.properties              # Application configuration
│   └── test/
│       └── java/.../EmployeeManagementApplicationTests.java  # Unit tests
├── pom.xml                                           # Maven dependencies
└── mvnw / mvnw.cmd                                   # Maven wrapper scripts
```

## Features

- **Employee Management**: Create, read, update, and delete employee records
- **Data Persistence**: MySQL database integration via Spring Data JPA
- **Security**: Spring Security for authentication and authorization
- **Validation**: Input validation for employee data

## Configuration

### Database Configuration

Configure your MySQL database in `src/main/resources/application.properties`:

```properties
spring.application.name=EMPLOYEE_MANAGEMENT

# Add your database configuration:
# spring.datasource.url=jdbc:mysql://localhost:3306/employee_db
# spring.datasource.username=root
# spring.datasource.password=your_password
# spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA/Hibernate settings:
# spring.jpa.hibernate.ddl-auto=update
# spring.jpa.show-sql=true
```

## Prerequisites

- Java Development Kit (JDK) 17 or higher
- MySQL Server (optional for development)
- Maven 3.6+

## Getting Started

### 1. Clone the repository

```bash
git clone <repository-url>
cd EMPLOYEE_MANAGEMENT
```

### 2. Configure database

Edit `src/main/resources/application.properties` to set your MySQL connection details.

### 3. Build the project

Using Maven wrapper:
```bash
./mvnw clean install
```

Or using Maven:
```bash
mvn clean install
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## API Endpoints

Currently, the controller and service are placeholder classes. Once implemented, typical endpoints would include:

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/employees` | List all employees |
| GET | `/employees/{id}` | Get employee by ID |
| POST | `/employees` | Create new employee |
| PUT | `/employees/{id}` | Update employee |
| DELETE | `/employees/{id}` | Delete employee |

## Entity Model

### Employee

| Field | Type | Description |
|-------|------|-------------|
| id | Long | Unique identifier |
| name | String | Employee name |
| email | String | Employee email address |

## Dependencies

- `spring-boot-starter-data-jpa` - JPA/Hibernate ORM
- `spring-boot-starter-security` - Security features
- `spring-boot-starter-thymeleaf` - Thymeleaf templating
- `spring-boot-starter-validation` - Input validation
- `spring-boot-starter-web` - Web/REST features
- `mysql-connector-j` - MySQL JDBC driver
- `lombok` - Code generation

## Development Status

This project is currently in the **initial development phase**:
- ✅ Basic project structure created
- ✅ Employee entity defined
- ✅ JPA Repository configured
- ⏳ Controller implementation pending
- ⏳ Service implementation pending
- ⏳ View templates pending

## License

This project is for educational/demonstration purposes.

## Author

Developed by Abhinav

