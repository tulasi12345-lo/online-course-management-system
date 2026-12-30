# Online Course Management System

## Project Overview
The Online Course Management System is a backend application developed using Java and Spring Boot. It provides REST APIs to manage courses, students, instructors, enrollments, and notifications.

## Technologies Used
- Java 25
- Spring Boot 4.1.1
- Spring Web MVC
- Spring Data JPA
- Spring Security
- MySQL
- Maven
- Postman

## Key Features
- Student registration and authentication.
- Course creation, retrieval, updating, and deletion.
- Student management.
- Instructor management.
- Student enrollment in courses.
- Course progress tracking.
- Enrollment status management.
- Notification management.
- Centralized exception handling.

## Project Architecture
The application follows a layered architecture:

- **Controller Layer:** Handles incoming HTTP requests and REST API endpoints.
- **Service Layer:** Contains business logic.
- **Repository Layer:** Handles database operations using Spring Data JPA.
- **Entity Layer:** Represents database entities.
- **Security Layer:** Handles application authentication and security.

## Database Configuration

The application uses MySQL with Spring Data JPA.

Create a database named `ocms_db` and configure these environment variables:

- `DB_USERNAME`
- `DB_PASSWORD`

Database URL:
`jdbc:mysql://localhost:3306/ocms_db`

## How to Run the Project

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Create the MySQL database `ocms_db`.
4. Configure the `DB_USERNAME` and `DB_PASSWORD` environment variables.
5. Run `OnlineCourseManagementApplication.java`.
6. Test the REST APIs using Postman.

## API Testing
REST API endpoints can be tested using Postman or the included `course-api.http` file.

## Author
Tulasi Jakkamsetti