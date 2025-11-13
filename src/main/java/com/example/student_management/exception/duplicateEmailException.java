package com.example.student_management.exception;

public class duplicateEmailException extends RuntimeException {
    public duplicateEmailException(String message) {
        super(message);
    }
}