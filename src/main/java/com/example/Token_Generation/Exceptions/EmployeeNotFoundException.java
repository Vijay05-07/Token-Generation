package com.example.Token_Generation.Exceptions;



public class EmployeeNotFoundException extends RuntimeException {
    private final String msg;

    public EmployeeNotFoundException(String msg) {
        super(msg);
        this.msg = msg;
    }
}
