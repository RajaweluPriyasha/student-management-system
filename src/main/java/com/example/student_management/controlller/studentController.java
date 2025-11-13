package com.example.student_management.controlller;

import com.example.student_management.entity.student;
import com.example.student_management.service.studentService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Student Management", description = "Student Management REST API")
public class studentController {
    
    @Autowired
    private studentService studentService;
    
    // Get all students
    @Operation(summary = "Get all students", description = "Retrieve list of all students")
    @GetMapping
    public ResponseEntity<List<student>> getAllStudents() {
        List<student> students = studentService.getAllStudents();
        return new ResponseEntity<>(students, HttpStatus.OK);
    }
    
    // Get student by ID
    @Operation(summary = "Get student by ID", description = "Retrieve a specific student by their ID")
    @GetMapping("/{id}")
    public ResponseEntity<student> getStudentById(@PathVariable Long id) {
        Optional<student> student = studentService.getStudentById(id);
        return student.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
                     .orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    
    // Create new student
     @Operation(summary = "Create student", description = "Create a new student")
    @PostMapping
    public ResponseEntity<student> createStudent(@Valid @RequestBody student student) {
        student createdStudent = studentService.createStudent(student);
        return new ResponseEntity<>(createdStudent, HttpStatus.CREATED);
    }
    
    // Update student
    @Operation(summary = "Update student", description = "Update an existing student")
    @PutMapping("/{id}")
    public ResponseEntity<student> updateStudent(@PathVariable Long id, @Valid @RequestBody student studentDetails) {
        student updatedStudent = studentService.updateStudent(id, studentDetails);
        return new ResponseEntity<>(updatedStudent, HttpStatus.OK);
    }
    
    // Delete student
    @Operation(summary = "Delete student", description = "Delete a student by ID")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
