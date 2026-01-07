package com.example.demo.ExceptionHandling;

public class StudentNotFoundException extends RuntimeException{

    public StudentNotFoundException(String message){

        super(message);
    }
}
