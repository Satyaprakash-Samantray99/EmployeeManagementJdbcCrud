package com.example.employee_management.exception;

public class EmployeeValidationException extends RuntimeException {

    public EmployeeValidationException(String message) {
        super(message);
    }
}