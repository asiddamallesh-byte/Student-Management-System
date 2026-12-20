# Student Management System

A full-stack Student Management System built using **Java 21, Spring Boot, and MongoDB Atlas**. The application provides a responsive web dashboard and REST APIs to manage student records with complete CRUD functionality.

## Live Demo

[Open Student Management System](https://student-management-system-qfee.onrender.com)

**Note:** The free Render service may take a little time to wake up after inactivity.

## Application Dashboard

![Student Management System Dashboard](Screenshot%202026-12-20%20233151.png)

## Features

- Add new student records
- View all students
- Search students by name, age, or email
- Update existing student details
- Delete student records
- Input validation for student information
- RESTful APIs with appropriate HTTP status codes
- MongoDB Atlas database integration
- Responsive web dashboard
- Centralized exception handling
- Automated unit and application context tests

## Technologies Used

| Technology | Purpose |
|---|---|
| Java 21 | Backend programming |
| Spring Boot | Backend framework |
| Spring Data MongoDB | Database integration |
| MongoDB Atlas | Cloud database |
| HTML | Frontend structure |
| CSS | Frontend styling |
| JavaScript | Frontend functionality |
| Maven | Build and dependency management |
| JUnit and Mockito | Automated testing |

## Project Structure

```text
studentmanagement/
├── src/
│   ├── main/
│   │   ├── java/com/example/studentmanagement/
│   │   │   ├── controller/
│   │   │   ├── service/
│   │   │   ├── repository/
│   │   │   ├── model/
│   │   │   ├── exception/
│   │   │   └── StudentmanagementApplication.java
│   │   └── resources/
│   │       ├── static/
│   │       │   └── index.html
│   │       └── application.properties
│   └── test/
│       └── java/com/example/studentmanagement/
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

## Prerequisites

- Java 21 or later
- MongoDB Atlas account
- Git
- VS Code or another Java IDE

The project includes the Maven Wrapper, so a separate Maven installation is not required.

## Configuration

The application reads its MongoDB connection string from an environment variable.

In `application.properties`:

```properties
spring.application.name=studentmanagement
spring.mongodb.uri=${MONGODB_URI}
```

Set the environment variable in PowerShell:

```powershell
$env:MONGODB_URI="mongodb+srv://USERNAME:PASSWORD@YOUR_CLUSTER.mongodb.net/studentdb?retryWrites=true&w=majority"
```

Replace the placeholders with your own MongoDB Atlas credentials and cluster address.

**Security:** Never commit database passwords, connection strings, or other credentials to GitHub.

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/asiddamallesh-byte/Student-Management-System.git
```

2. Open the project folder in VS Code.

3. Configure the `MONGODB_URI` environment variable.

4. Start the Spring Boot application:

```powershell
.\mvnw.cmd spring-boot:run
```

5. Open the application in your browser:

```text
http://localhost:8080/
```

## REST API Endpoints

Base URL: `/students`

| HTTP Method | Endpoint | Description |
|---|---|---|
| POST | `/students` | Add a student |
| GET | `/students` | Retrieve all students |
| GET | `/students/{id}` | Retrieve a student by ID |
| PUT | `/students/{id}` | Update student details |
| DELETE | `/students/{id}` | Delete a student |

## Validation

The application validates student information:

- Student name cannot be empty.
- Email must have a valid format.
- Age must be between 1 and 120.

Invalid input is handled through centralized exception handling and returns appropriate HTTP error responses.

## Database

The application uses MongoDB Atlas for cloud database storage.

- Database: `studentdb`
- Collection: `students`

## Running Tests

Run the automated test suite using:

```powershell
.\mvnw.cmd clean test
```

The project currently has **7 automated tests**, covering application context loading and student service operations.

## Future Improvements

- User authentication and authorization
- Pagination and sorting
- Dashboard analytics

## Author

Developed as a Java Spring Boot project to demonstrate practical skills in backend development, REST API design, MongoDB integration, automated testing, and frontend-backend communication.
