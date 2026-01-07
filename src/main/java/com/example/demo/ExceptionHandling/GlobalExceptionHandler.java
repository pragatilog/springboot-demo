package com.example.demo.ExceptionHandling;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;


import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

    @RestControllerAdvice
    public class GlobalExceptionHandler {

        @ExceptionHandler(MethodArgumentNotValidException.class)
        public ResponseEntity<?> handleStudentNotFound(MethodArgumentNotValidException ex) {

            Map<String, Object> errors = new HashMap<>();

            errors.put("timestamp", LocalDateTime.now().toString());
            errors.put("status", 400);
            errors.put("error", "Validation Failed");


            Map<String, String>  fieldErrors = new HashMap<>();
            ex.getBindingResult().getFieldErrors().forEach(err -> fieldErrors.put(err.getField(), err.getDefaultMessage()));
            errors.put("messages", fieldErrors);

            return new ResponseEntity<>(errors, HttpStatus.BAD_REQUEST);
        }

    }


