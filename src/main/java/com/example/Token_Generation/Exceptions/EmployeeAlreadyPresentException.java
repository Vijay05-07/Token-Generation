package com.example.Token_Generation.Exceptions;

public class EmployeeAlreadyPresentException extends RuntimeException{
    public EmployeeAlreadyPresentException(String msg){
        super(msg);
    }
}
