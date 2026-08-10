package com.example.employee_management.exception;

public class EmployeeBatchOperationException extends RuntimeException {

    public EmployeeBatchOperationException(
            String message,
            Throwable cause) {

        super(message, cause);
    }
}