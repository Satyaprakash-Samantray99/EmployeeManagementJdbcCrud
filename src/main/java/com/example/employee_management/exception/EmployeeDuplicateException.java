package com.example.employee_management.exception;

public class EmployeeDuplicateException extends RuntimeException {

    public EmployeeDuplicateException(String message) {
        super(message);
    }

    public EmployeeDuplicateException(String message, Throwable cause) {
        super(message, cause);
    }
}