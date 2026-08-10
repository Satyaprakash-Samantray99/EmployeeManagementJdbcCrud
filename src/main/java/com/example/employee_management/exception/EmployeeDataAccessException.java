package com.example.employee_management.exception;

public class EmployeeDataAccessException extends RuntimeException {

    public EmployeeDataAccessException(String message, Throwable cause) {
        super(message, cause);
    }
}