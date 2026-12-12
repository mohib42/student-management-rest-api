# 🎓 Student Management REST API

<p align="center">

**A RESTful Web Service for Managing Student Information Using Java Spring Boot**

Built with Java, Spring Boot, Maven, and REST API Architecture.

</p>

---

## 📌 Project Overview

The **Student Management REST API** is a backend application developed using Java and Spring Boot. It provides a simple and structured way to manage student information through RESTful web services.

This project demonstrates the fundamental concepts of backend development, REST API design, HTTP methods, request handling, response management, input validation, and CRUD (Create, Read, Update, Delete) operations.

The application uses an in-memory `ArrayList` to store student records instead of a traditional database, as required by the assignment.

The API allows clients to add new students, retrieve all student records, search for individual students, update existing information, and delete student records.

---

## 🎯 Project Objectives

The main objectives of this project are:

- To understand RESTful API architecture.
- To develop backend applications using Java Spring Boot.
- To implement complete CRUD operations.
- To understand HTTP request and response handling.
- To work with JSON data.
- To implement input validation.
- To manage HTTP status codes properly.
- To test REST API endpoints using Postman.
- To understand how controllers and model classes work in Spring Boot.
- To organize a Java backend project using Maven.

---

## 🛠️ Technologies Used

| Technology | Purpose |
|---|---|
| Java 17+ | Programming Language |
| Spring Boot 3.4.5 | Backend Framework |
| Spring Web | REST API Development |
| Spring Validation | Input Validation |
| Maven | Dependency Management and Build Tool |
| ArrayList | In-Memory Data Storage |
| JSON | Data Exchange Format |
| Postman | API Testing |
| Git | Version Control |
| GitHub | Source Code Hosting |
| Apache Tomcat | Embedded Web Server |

---

## 🏗️ System Architecture

The application follows a simple layered architecture.

**Client → REST Controller → Student Model → In-Memory ArrayList**

### 1. Client Layer
The client communicates with the backend API using HTTP requests. Postman is used to send requests and inspect responses.

### 2. Controller Layer
The Student Controller handles incoming HTTP requests and performs the required CRUD operations.

### 3. Model Layer
The Student Model defines the structure of student information, including:

- Student ID
- Student Name
- Email Address
- Department
- Semester

### 4. Data Storage Layer
An `ArrayList` is used to temporarily store student records in application memory.

---

## 📂 Project Structure

```text
student-management/
│
├── src/
│   └── main/
│       ├── java/
│       │   └── com/
│       │       └── example/
│       │           └── studentmanagement/
│       │               │
│       │               ├── StudentManagementApplication.java
│       │               │
│       │               ├── controller/
│       │               │   └── StudentController.java
│       │               │
│       │               └── model/
│       │                   └── Student.java
│       │
│       └── resources/
│           └── application.properties
│
├── postman/
│   └── Student-Management-API.postman_collection.json
│
├── .gitignore
├── pom.xml
└── README.md
```

---

## ⚙️ Application Requirements

Before running the application, make sure the following software is installed:

| Software | Requirement |
|---|---|
| Java JDK | Version 17 or later |
| Apache Maven | Version 3.6 or later |
| Postman | Latest available version |
| IDE | VS Code / IntelliJ IDEA / Eclipse |
| Git | For version control |

---

## 🚀 Installation and Setup

### Step 1: Clone the Repository

Clone the project from GitHub:

```bash
git clone https://github.com/YOUR_USERNAME/student-management-rest-api.git
```

### Step 2: Navigate to Project Directory

```bash
cd student-management-rest-api
```

### Step 3: Verify Java Installation

```bash
java -version
```

### Step 4: Verify Maven Installation

```bash
mvn -version
```

### Step 5: Download Dependencies

```bash
mvn clean install
```

### Step 6: Run the Application

```bash
mvn spring-boot:run
```

Alternatively, run the main application class:

`StudentManagementApplication.java`

### Step 7: Verify the Application

Once the application starts successfully, the embedded Tomcat server will run on:

```text
http://localhost:8080
```

To retrieve all student records, open:

```text
http://localhost:8080/api/students
```

Initially, the response will be:

```json
[]
```

This indicates that the application is running and no student records have been added yet.

---

## 🔗 REST API Endpoints

The application provides five main REST API endpoints.

| No. | HTTP Method | Endpoint | Description |
|---|---|---|---|
| 1 | POST | `/api/students` | Add a new student |
| 2 | GET | `/api/students` | Retrieve all students |
| 3 | GET | `/api/students/{id}` | Retrieve a student by ID |
| 4 | PUT | `/api/students/{id}` | Update student information |
| 5 | DELETE | `/api/students/{id}` | Delete a student |

---

## 📝 API Documentation and Examples

### 1. Add a New Student

**HTTP Method:** POST

**Endpoint:**

```text
http://localhost:8080/api/students
```

**Request Header:**

```text
Content-Type: application/json
```

**Request Body:**

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

**Expected Response:**

HTTP Status: `201 Created`

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

**Explanation:**

This endpoint accepts student information in JSON format and adds a new student record to the in-memory ArrayList.

---

### 2. Retrieve All Students

**HTTP Method:** GET

**Endpoint:**

```text
http://localhost:8080/api/students
```

**Expected Response:**

HTTP Status: `200 OK`

```json
[
  {
    "id": 101,
    "name": "Rahim Ahmed",
    "email": "rahim@gmail.com",
    "department": "ICT",
    "semester": "5th"
  }
]
```

**Explanation:**

This endpoint retrieves all student records currently available in the application.

---

### 3. Retrieve Student by ID

**HTTP Method:** GET

**Endpoint:**

```text
http://localhost:8080/api/students/101
```

**Expected Response:**

HTTP Status: `200 OK`

```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

**Explanation:**

This endpoint searches for a student using a unique student ID and returns the corresponding student information.

If the requested student does not exist, the API returns:

```text
404 Not Found
```

---

### 4. Update Student Information

**HTTP Method:** PUT

**Endpoint:**

```text
http://localhost:8080/api/students/101
```

**Request Header:**

```text
Content-Type: application/json
```

**Request Body:**

```json
{
  "id": 101,
  "name": "Rahim Hasan",
  "email": "rahimhasan@gmail.com",
  "department": "ICT",
  "semester": "6th"
}
```

**Expected Response:**

HTTP Status: `200 OK`

```json
{
  "id": 101,
  "name": "Rahim Hasan",
  "email": "rahimhasan@gmail.com",
  "department": "ICT",
  "semester": "6th"
}
```

**Explanation:**

This endpoint updates an existing student's information based on the provided ID.

---

### 5. Delete a Student

**HTTP Method:** DELETE

**Endpoint:**

```text
http://localhost:8080/api/students/101
```

**Expected Response:**

HTTP Status: `204 No Content`

**Explanation:**

This endpoint removes the student record associated with the specified ID from the ArrayList.

A successful DELETE operation returns an empty response body with HTTP status 204.

---

## 📮 API Testing with Postman

Postman is used to test all REST API endpoints and verify the correctness of the application.

The project includes a ready-to-use Postman Collection.

**Postman Collection Location:**

```text
postman/Student-Management-API.postman_collection.json
```

### How to Import the Collection

1. Open Postman.
2. Click the Import button.
3. Select the Postman collection JSON file.
4. Import the collection.
5. Make sure the Spring Boot application is running.
6. Execute the API requests one by one.

### Recommended Testing Sequence

| Test Case | Method | Expected Status |
|---|---|---|
| Add Student | POST | 201 Created |
| Get All Students | GET | 200 OK |
| Get Student by ID | GET | 200 OK |
| Update Student | PUT | 200 OK |
| Delete Student | DELETE | 204 No Content |
| Get Non-existing Student | GET | 404 Not Found |

### Additional Validation Tests

The application also supports additional error-handling scenarios:

- Adding a student with an invalid email address.
- Submitting an empty or invalid required field.
- Attempting to add a duplicate student ID.
- Retrieving a student using a non-existing ID.
- Updating or deleting a student that does not exist.

These tests help verify the API's validation and error-handling behavior.

---

## 🛡️ Input Validation and Error Handling

The project uses Jakarta Bean Validation to validate incoming student data.

Validation helps prevent invalid student information from being accepted by the API.

The application supports the following HTTP status codes:

| Status Code | Meaning | Usage |
|---|---|---|
| 200 | OK | Successful GET and PUT |
| 201 | Created | Student successfully added |
| 204 | No Content | Student successfully deleted |
| 400 | Bad Request | Invalid input data |
| 404 | Not Found | Student ID does not exist |
| 409 | Conflict | Duplicate student ID |

Proper HTTP status codes make the API easier to understand and integrate with other applications.

---

## 💾 Data Storage Strategy

This application uses Java's `ArrayList` collection to store student records.

### Why ArrayList?

- Easy to implement and understand.
- Supports dynamic data storage.
- Allows adding and removing student objects.
- Suitable for demonstrating basic CRUD operations.
- Does not require an external database configuration.

### Important Note

The application uses in-memory storage.

Therefore:

- Student records are stored only while the application is running.
- Data is not permanently saved.
- All student records are cleared when the application restarts.
- No external database is required.

This storage approach follows the assignment requirement.

---

## 🧠 Key Concepts Demonstrated

This project demonstrates several important Java backend development concepts:

1. **Spring Boot:** Creating and running a Java backend application.
2. **REST Architecture:** Designing HTTP-based API endpoints.
3. **CRUD Operations:** Creating, reading, updating, and deleting student records.
4. **JSON Processing:** Receiving and returning structured JSON data.
5. **HTTP Methods:** Understanding POST, GET, PUT, and DELETE.
6. **Dependency Injection:** Using Spring-managed application components.
7. **Data Validation:** Validating incoming request data.
8. **Exception Handling:** Managing invalid requests and missing records.
9. **Maven:** Managing project dependencies and building the application.
10. **Postman:** Testing API functionality and responses.

---

## 🔮 Future Improvements

Although this assignment uses an in-memory ArrayList, the project can be extended with additional features in the future:

- Integrate PostgreSQL or MySQL for permanent data storage.
- Implement Spring Data JPA and Hibernate.
- Add user authentication and authorization using Spring Security.
- Introduce role-based access control.
- Implement pagination and sorting.
- Add search functionality by student name or department.
- Create a React-based frontend application.
- Add automated unit and integration tests.
- Implement centralized exception handling.
- Deploy the application to a cloud platform.

These improvements would make the application more suitable for real-world student management systems.

---

## 📚 Learning Outcomes

After completing this project, the following skills have been practiced:

- Java backend development.
- Spring Boot application development.
- REST API implementation.
- HTTP communication.
- JSON request and response handling.
- CRUD operation implementation.
- Basic validation and error handling.
- Maven project management.
- API testing with Postman.
- Git and GitHub version control.

---

## 👨‍💻 Author

**Name:**Md. Mohib Hasan

**Department:** Information and Communication Technology (ICT)

**University:** Maulana Bhashani Science and Technology University

**Project:** Student Management REST API

**Technology:** Java | Spring Boot | Maven | REST API

---

## 📄 License

This project was developed for educational and academic purposes.

---

## ⭐ Conclusion

The Student Management REST API successfully demonstrates how to develop a basic backend application using Java and Spring Boot.

By implementing the five essential CRUD endpoints, the application provides the fundamental functionality required to manage student records.

The project also demonstrates RESTful API design, JSON communication, input validation, HTTP status handling, and API testing with Postman.

This assignment provides a practical foundation for understanding backend development and serves as a starting point for building more advanced, database-driven applications.
