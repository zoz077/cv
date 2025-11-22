# Student Project Management System

A complete web application for managing student projects based on their grades. The application includes both frontend and backend components.

## Features

- **Project Management**: Add, view, edit, and delete student projects
- **Student Management**: Manage student information
- **Grade-based Filtering**: Filter projects by grades (A, B, C, D, F)
- **Search Functionality**: Search projects and students
- **Responsive Design**: Works on desktop and mobile devices

## Technology Stack

### Frontend
- HTML5
- CSS3
- JavaScript (ES6+)

### Backend
- Java (JDK 8+)
- Servlet API
- MySQL Database
- Maven for dependency management
- Gson for JSON processing

## Project Structure

```
student-project-management/
├── frontend/
│   ├── index.html
│   ├── styles.css
│   └── script.js
└── backend/
    ├── src/main/java/
    │   ├── controller/
    │   │   ├── ProjectServlet.java
    │   │   └── StudentServlet.java
    │   ├── dao/
    │   │   ├── ProjectDAO.java
    │   │   └── StudentDAO.java
    │   ├── model/
    │   │   ├── Project.java
    │   │   └── Student.java
    │   └── util/
    │       ├── DatabaseConnection.java
    │       └── CorsFilter.java
    ├── pom.xml
    └── web.xml
```

## Setup Instructions

### Prerequisites
- Java Development Kit (JDK) 8 or higher
- Apache Maven
- MySQL Database
- Apache Tomcat (or any other servlet container)

### Backend Setup

1. Create a MySQL database named `student_projects`
2. Update the database connection details in `util/DatabaseConnection.java`:
   ```java
   private static final String URL = "jdbc:mysql://localhost:3306/student_projects";
   private static final String USERNAME = "your_username";
   private static final String PASSWORD = "your_password";
   ```
3. Create the required tables:
   ```sql
   CREATE TABLE students (
       id INT AUTO_INCREMENT PRIMARY KEY,
       name VARCHAR(255) NOT NULL,
       email VARCHAR(255) NOT NULL,
       average_grade VARCHAR(2)
   );
   
   CREATE TABLE projects (
       id INT AUTO_INCREMENT PRIMARY KEY,
       student_name VARCHAR(255) NOT NULL,
       project_title VARCHAR(255) NOT NULL,
       project_description TEXT,
       grade VARCHAR(2),
       submission_date DATE
   );
   ```
4. Build the project using Maven:
   ```bash
   cd backend
   mvn clean package
   ```
5. Deploy the generated WAR file to your servlet container

### Frontend Setup

The frontend files are located in the `frontend/` directory. They can be served directly by a web server or included in the backend application.

## API Endpoints

- `GET /api/projects` - Get all projects
- `POST /api/projects` - Add a new project
- `PUT /api/projects` - Update a project
- `DELETE /api/projects` - Delete a project
- `GET /api/students` - Get all students
- `POST /api/students` - Add a new student
- `PUT /api/students` - Update a student
- `DELETE /api/students` - Delete a student

## Usage

1. Start your servlet container
2. Access the application through your web browser
3. Use the navigation tabs to switch between Projects, Students, and Add Project views
4. Add, edit, or delete projects and students as needed
5. Use search and filter options to find specific records

## License

This project is created for educational purposes.