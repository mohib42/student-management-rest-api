package com.example.studentmanagement.controller;

import com.example.studentmanagement.model.Student;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    // In-memory storage as permitted by the assignment.
    private final List<Student> students = new ArrayList<>();

    // Create: POST /api/students
    @PostMapping
    public ResponseEntity<?> addStudent(@Valid @RequestBody Student student) {
        boolean duplicateId = students.stream()
                .anyMatch(existing -> existing.getId().equals(student.getId()));

        if (duplicateId) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Student ID already exists: " + student.getId());
        }

        students.add(student);
        return ResponseEntity.status(HttpStatus.CREATED).body(student);
    }

    // Read all: GET /api/students
    @GetMapping
    public ResponseEntity<List<Student>> getAllStudents() {
        return ResponseEntity.ok(students);
    }

    // Read one: GET /api/students/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> getStudentById(@PathVariable Integer id) {
        Optional<Student> student = students.stream()
                .filter(item -> item.getId().equals(id))
                .findFirst();

        if (student.isPresent()) {
            return ResponseEntity.ok(student.get());
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found with ID: " + id);
    }

    // Update: PUT /api/students/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> updateStudent(
            @PathVariable Integer id,
            @Valid @RequestBody Student updatedStudent) {

        for (int i = 0; i < students.size(); i++) {
            if (students.get(i).getId().equals(id)) {
                updatedStudent.setId(id); // URL ID is authoritative.
                students.set(i, updatedStudent);
                return ResponseEntity.ok(updatedStudent);
            }
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found with ID: " + id);
    }

    // Delete: DELETE /api/students/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Integer id) {
        boolean removed = students.removeIf(student -> student.getId().equals(id));

        if (removed) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Student not found with ID: " + id);
    }
}
