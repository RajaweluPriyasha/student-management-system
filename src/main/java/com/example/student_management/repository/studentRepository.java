package com.example.student_management.repository;

import com.example.student_management.entity.student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface studentRepository extends JpaRepository<student, Long> {
    boolean existsByEmail(String email);
}