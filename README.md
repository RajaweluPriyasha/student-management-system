<<<<<<< HEAD
# Student Management System

A RESTful API for managing students built with Spring Boot.

## Features
- Create, Read, Update, Delete (CRUD) students
- RESTful API endpoints
- Exception handling
- In-memory H2 database
- Email duplication check

## Technologies Used
- Java 17
- Spring Boot 3.x
- Spring Data JPA
- H2 Database
- Maven

## API Endpoints

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create new student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## Request/Response Examples

### Create Student
**POST** `/api/students`
```json
{
    "name": "Rajawelu Priyasha",
    "email": "priyashaasha@gmail.com",
    "course": "Software Engineer",
    "age": 24
}
=======
# student-management-system
Student Management REST API using Spring Boot
>>>>>>> 63a29130e089576c3c2cb7a2416eb2a6e89b97b8
