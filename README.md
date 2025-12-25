# Sciqus Backend Developer Task (Backend + Frontend)

## Project Description
This project is a Student–Course Management System developed as part of the Sciqus Backend Developer Task.

It provides a Spring Boot REST API for managing courses and students and a simple HTML + CSS + JavaScript frontend that consumes these APIs.

It follows a layered architecture.
(Controller → Service → Repository → Database)

## Tech Stack

### Backend
- Java 17
- Spring Boot
- Spring Data JPA
- MySQL
- Postman (API testing)

### Frontend
- HTML
- CSS
- JavaScript (Fetch API)

## Features

### Backend Features
- Add new courses and fetch courses
- Add students and assign them to a course
- Fetch all students with course details
- Fetch students by course ID
- RESTful API design
- Proper entity relationships using JPA

### Frontend Features
- Add Course form
- Add Student form with course dropdown

## Project Structure
backendtask/
├── src/main/java/com/sciqus/backendtask
│   ├── controller
│   ├── service
│   ├── repository
│   ├── entity
│   └── BackendtaskApplication.java
│
├── src/main/resources
│   └── application.properties
│
├── frontend/
│   ├── index.html        # Add Course
│   ├── add-student.html  # Add Student
│   ├── students.html     # View Students
│   ├── script.js
│   └── style.css
│
├── schema.sql
├── README.md
└── pom.xml


## Database Setup
1. Create database `student_course_db`
2. Run `schema.sql` to create tables

## API Endpoints

### Add Course
POST `/api/courses`

### Add Student
POST `/api/students?courseId={id}`

### Get All Students
GET `/api/students`

### Get Students by Course
GET `/api/students/course/{courseId}`

## How to Run
### Backend
1. Open the project in VS Code
2. Update `application.properties` with MySQL credentials
3. Run `BackendtaskApplication.java`
4. Backend server will start on: http://localhost:8080

### Frontend
1. Open the frontend folder
2. Open index.html using Live Server or directly in a browser
3. Ensure backend is running on port 8080
4. Use the UI to add courses, add students, and view students

## API Testing
All REST APIs were tested using Postman with appropriate request bodies and query parameters.

## Author
Rashmi Sathe