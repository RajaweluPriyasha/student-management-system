package com.example.student_management.service;

import com.example.student_management.entity.student;
import com.example.student_management.exception.resourceNotFoundException;
import com.example.student_management.exception.duplicateEmailException;
import com.example.student_management.repository.studentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class studentService {
    
    @Autowired
    private studentRepository studentRepository;
    
    // Get all students
    public List<student> getAllStudents() {
        return studentRepository.findAll();
    }
    
    // Get student by ID
    public Optional<student> getStudentById(Long id) {
        return studentRepository.findById(id);
    }
    
    // Create new student
    public student createStudent(student student) {
        // Check if email already exists
        if (studentRepository.existsByEmail(student.getEmail())) {
            throw new duplicateEmailException("Email already exists: " + student.getEmail());
        }
        return studentRepository.save(student);
    }
    
    // Update student
    public student updateStudent(Long id, student studentDetails) {
        student student = studentRepository.findById(id)
            .orElseThrow(() -> new resourceNotFoundException("Student not found with id: " + id));
        
        // Update all fields
        student.setName(studentDetails.getName());
        student.setEmail(studentDetails.getEmail());
        student.setCourse(studentDetails.getCourse());
        student.setAge(studentDetails.getAge());
        
        return studentRepository.save(student);
    }
    
    // Delete student
    public void deleteStudent(Long id) {
        student student = studentRepository.findById(id)
            .orElseThrow(() -> new resourceNotFoundException("Student not found with id: " + id));
        studentRepository.delete(student);
    }
}
