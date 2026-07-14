package com.example.Token_Generation.Exceptions;



public class EmployeeFoundException extends RuntimeException {
    private final String message;

    public EmployeeFoundException(String message) {
        super(message);
        this.message = message;
    }
}