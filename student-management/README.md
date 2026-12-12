# Student Management REST API

A Spring Boot REST API assignment implementing Student CRUD operations using an in-memory `ArrayList`.

## Requirements
- Java 17 or later
- Maven 3.6+ (or an IDE with Maven support)
- Postman (for API testing)

## Run the project
1. Extract the ZIP file.
2. Open the `student-management` folder in IntelliJ IDEA, Eclipse, or Spring Tool Suite as a Maven project.
3. Wait for Maven to download dependencies.
4. Run `src/main/java/com/example/studentmanagement/StudentManagementApplication.java`.
5. The API will run at `http://localhost:8080`.

Alternatively, from this folder run:
```bash
mvn spring-boot:run
```

## API endpoints

| Method | URL | Description |
|---|---|---|
| POST | `/api/students` | Add a student |
| GET | `/api/students` | Get all students |
| GET | `/api/students/{id}` | Get student by ID |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## Sample POST body
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "ICT",
  "semester": "5th"
}
```

For POST and PUT requests in Postman, select **Body > raw > JSON** and use `Content-Type: application/json`.

## Suggested testing order
1. POST `/api/students` with the sample JSON (expect 201 Created).
2. GET `/api/students` (expect 200 OK).
3. GET `/api/students/101` (expect 200 OK).
4. PUT `/api/students/101` with updated JSON (expect 200 OK).
5. DELETE `/api/students/101` (expect 204 No Content).
6. GET `/api/students/999` to demonstrate 404 Not Found.

## Notes
- Data is stored in memory as required by the assignment. All students are cleared when the application restarts.
- Invalid input is rejected by Jakarta Bean Validation with HTTP 400.
- Duplicate student IDs return HTTP 409.
- Take your own Postman screenshots after running the API. Do not submit fabricated screenshots.
