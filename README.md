# Student Management System

A full-stack web application built with **Spring Boot**, **Spring MVC**, **Spring Data JPA (Hibernate)**, **MySQL**, and **Thymeleaf** for managing student records with form validation.

## Tech Stack
- **Backend:** Java, Spring Boot, Spring MVC, Spring Data JPA, Bean Validation (`@Valid`)
- **Frontend:** Thymeleaf, HTML5, Bootstrap
- **Database:** MySQL
- **Build Tool:** Maven

## Architecture
- **Controller Layer:** Handles HTTP requests (`@GetMapping`, `@PostMapping`), `@Valid` form validation, and `BindingResult`
- **Service Layer:** Contains business logic and converts between Entity and DTO
- **Repository Layer:** Extends `JpaRepository` for database operations
- **Entity & DTO Layer:** JPA `@Entity` for database tables and DTOs for view/form data transfer

## Features (Current Version)
- View list of students (`/students`)
- Add a new student with validation (`/students/add`, `POST /students`)
- Edit existing student details (`/students/{studentId}/edit`, `POST /student/{studentId}`)

## How to Run Locally
1. Create a MySQL database (e.g., `studentmanagement`).
2. Create `src/main/resources/application-local.properties` (ignored by Git) with your local database credentials to override `application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/studentmanagement
   spring.datasource.username=your_local_mysql_username
   spring.datasource.password=your_local_mysql_password
3. Run the application using Maven Wrapper or your IDE:
   ```bash
   ./mvnw spring-boot:run
   ```
   *(On Windows CMD/PowerShell: `.\mvnw.cmd spring-boot:run`)*
4. Open `http://localhost:8080/students` in your browser.

## Planned Improvements
- Course management module and student-course enrollment support