A robust and secure REST API for managing tertiary education students with advanced search, filtering, and authentication capabilities.
Features • Quick Start • API Documentation • Contributing

📋 Table of Contents

Overview
Features
Tech Stack
Prerequisites
Installation
Configuration
API Documentation
Security
Testing
Deployment
Contributing
License
Contact

🌟 Overview
Student Tutoring Backend API is a comprehensive Spring Boot application designed for educational institutions to manage tertiary student records efficiently. Built with modern Java technologies, it provides a secure, scalable, and feature-rich platform for student information management.
Why This Project?

✨ Production-Ready: Built with enterprise-grade Spring Boot framework
🔒 Secure by Design: JWT authentication with role-based access control
🚀 High Performance: Optimized queries with proper indexing and pagination
📊 Rich Features: Advanced search, filtering, sorting, and statistics
🎨 Clean Architecture: Well-structured codebase following best practices
📖 Well Documented: Comprehensive API documentation and examples

✨ Features
🔐 Authentication & Authorization

JWT Token-Based Authentication - Secure stateless authentication
Role-Based Access Control (RBAC) - Three roles: USER, TUTOR, ADMIN
Password Encryption - BCrypt password hashing
Secure Endpoints - Protected API routes with Spring Security

👨‍🎓 Student Management

Full CRUD Operations - Create, Read, Update, Delete student records
Comprehensive Student Profiles - Track all essential student information
Academic Records - GPA tracking, enrollment dates, graduation timelines
Contact Management - Emergency contacts and communication details

🔍 Advanced Search & Filtering

Full-Text Search - Search across multiple fields simultaneously
Multi-Criteria Filtering - Filter by university, major, year, education level, GPA, status
Specification-Based Queries - Dynamic query building with JPA Specifications
Date Range Queries - Filter by enrollment periods
GPA Range Filtering - Find students within specific GPA ranges

📊 Sorting & Pagination

Flexible Sorting - Sort by any field (name, GPA, date, etc.)
Bidirectional Sorting - Ascending or descending order
Pagination Support - Efficient data retrieval with configurable page sizes
Total Count Metadata - Complete pagination information

📈 Statistics & Analytics

Student Count - By university, major, education level
Average GPA Calculation - By major or other criteria
Filter Options - Get distinct values for dropdowns

🛡️ Data Validation

Input Validation - Comprehensive validation rules
Email Validation - Proper email format checking
Unique Constraints - Prevent duplicate emails and student IDs
Range Validation - GPA (0.0-4.0), Year (1-10)

🎯 Additional Features

Global Exception Handling - Consistent error responses
Audit Trails - Created/Updated timestamps
Active Status Tracking - Soft delete functionality
Database Indexing - Optimized query performance

🛠️ Tech Stack
Core Technologies

Java 17 - Latest LTS version with modern language features
Spring Boot 3.2.0 - Industry-standard framework
Spring Security - Authentication and authorization
Spring Data JPA - Data persistence and ORM
Hibernate - JPA implementation

Database

PostgreSQL 12+ - Robust relational database
HikariCP - High-performance connection pooling

Security

JWT (JSON Web Tokens) - Stateless authentication
BCrypt - Password hashing algorithm

Build & Development

Maven - Dependency management and build tool
Lombok - Reduce boilerplate code
Spring DevTools - Enhanced development experience

Testing & Monitoring

Spring Boot Actuator - Production-ready monitoring
JUnit 5 - Unit testing framework
Spring Security Test - Security testing utilities

📦 Prerequisites
Before you begin, ensure you have the following installed:

Java Development Kit (JDK) 17 or higher

bash  java -version

Maven 3.6+

bash  mvn -version

PostgreSQL 12+

bash  psql --version

Git

bash  git --version

VS Code (Recommended) with Java Extension Pack

🚀 Installation
1. Clone the Repository
bashgit clone https://github.com/yourusername/student-tutoring-backend.git
cd student-tutoring-backend
2. Set Up Database
Create a PostgreSQL database:
sqlCREATE DATABASE student_tutoring_db;
Or use the provided SQL script:
bashpsql -U postgres -f database-setup.sql
3. Configure Application
Edit src/main/resources/application.properties:
propertiesspring.datasource.url=jdbc:postgresql://localhost:5432/student_tutoring_db
spring.datasource.username=your_username
spring.datasource.password=your_password

# Change JWT secret in production!
jwt.secret=your-secret-key-here
4. Build the Project
bashmvn clean install
5. Run the Application
Option A: Using Maven
bashmvn spring-boot:run
Option B: Using Java
bashjava -jar target/student-tutoring-app-1.0.0.jar
Option C: Using VS Code

Open project in VS Code
Press F5 or click Run > Start Debugging

The application will start on http://localhost:8080
⚙️ Configuration
Environment Variables
For production, use environment variables:
bashexport SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/student_tutoring_db
export SPRING_DATASOURCE_USERNAME=your_username
export SPRING_DATASOURCE_PASSWORD=your_password
export JWT_SECRET=your-production-secret-key
Application Profiles

Development: application-dev.properties
Production: application-prod.properties

Activate a profile:
bashmvn spring-boot:run -Dspring-boot.run.profiles=dev
📚 API Documentation
Base URL
http://localhost:8080/api
Authentication Endpoints
Register User
httpPOST /api/auth/register
Content-Type: application/json

{
  "username": "john_doe",
  "email": "john@example.com",
  "password": "password123",
  "firstName": "John",
  "lastName": "Doe",
  "roles": ["user"]
}
Login
httpPOST /api/auth/login
Content-Type: application/json

{
  "username": "john_doe",
  "password": "password123"
}
Response:
json{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
  "type": "Bearer",
  "id": 1,
  "username": "john_doe",
  "email": "john@example.com",
  "roles": ["ROLE_USER"]
}
Student Endpoints
All student endpoints require JWT token in header:
Authorization: Bearer <your-jwt-token>
Create Student
httpPOST /api/students
Authorization: Bearer <token>
Content-Type: application/json

{
  "firstName": "Jane",
  "lastName": "Smith",
  "email": "jane.smith@university.edu",
  "studentId": "STU123456",
  "university": "Harvard University",
  "major": "Computer Science",
  "yearOfStudy": 2,
  "phoneNumber": "+1234567890",
  "educationLevel": "UNDERGRADUATE",
  "gpa": 3.8,
  "active": true
}
Get All Students (Paginated)
httpGET /api/students?page=0&size=10&sortBy=lastName&sortDirection=ASC
Authorization: Bearer <token>
Search Students
httpGET /api/students/search?keyword=computer&page=0&size=10
Authorization: Bearer <token>
Filter Students
httpGET /api/students/filter?university=Harvard&major=Computer%20Science&yearOfStudy=2
Authorization: Bearer <token>
Advanced Search
httpPOST /api/students/advanced-search?page=0&size=10
Authorization: Bearer <token>
Content-Type: application/json

{
  "university": "Harvard University",
  "minGpa": 3.5,
  "maxGpa": 4.0,
  "educationLevel": "UNDERGRADUATE"
}
Update Student
httpPUT /api/students/{id}
Authorization: Bearer <token>
Content-Type: application/json

{
  // Updated student data
}
Delete Student
httpDELETE /api/students/{id}
Authorization: Bearer <token>
Statistics
httpGET /api/students/statistics/count-by-university?university=Harvard
GET /api/students/statistics/average-gpa-by-major?major=Computer%20Science
Education Levels

UNDERGRADUATE
POSTGRADUATE
DOCTORATE

User Roles & Permissions
RolePermissionsUSERView all studentsTUTORView, Create, Update studentsADMINFull access (including Delete)
🔒 Security
JWT Configuration
The application uses JWT tokens for authentication:

Token Expiration: 24 hours (configurable)
Refresh Token: 7 days (configurable)
Algorithm: HMAC SHA-256

Security Best Practices

✅ Password encryption with BCrypt
✅ Role-based access control
✅ Input validation and sanitization
✅ SQL injection prevention (JPA/Hibernate)
✅ CORS configuration
✅ Secure headers with Spring Security
⚠️ Change JWT secret in production!
⚠️ Use HTTPS in production!

🧪 Testing
Using Thunder Client (VS Code)

Install Thunder Client extension
Import API_EXAMPLES.http
Test all endpoints

Using cURL
bash# Register
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","email":"test@example.com","password":"password123","firstName":"Test","lastName":"User"}'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{"username":"testuser","password":"password123"}'

# Get students (use token from login)
curl -X GET http://localhost:8080/api/students \
  -H "Authorization: Bearer YOUR_TOKEN_HERE"
Unit Tests
bashmvn test
🚀 Deployment
Docker Deployment
bashdocker-compose up -d
Traditional Server
bashmvn clean package
java -jar target/student-tutoring-app-1.0.0.jar

Cloud Platforms
AWS: Elastic Beanstalk, ECS, EC2
Heroku: Git push deployment
Azure: App Service
Google Cloud: Cloud Run, App Engine

Coding Standards

Follow Java naming conventions
Write meaningful commit messages
Add unit tests for new features
Update documentation as needed
Use Lombok annotations appropriately

📝 License
This project is licensed under the MIT License - see the LICENSE file for details.
📧 Contact
Sihle Mncwango - Fortunesihle5@gmail.com.com
Project Link: https://github.com/yourusername/student-tutoring-backend
🙏 Acknowledgments

Spring Boot
Spring Security
PostgreSQL
JWT.io
Lombok
