package com.Feedback.StrategyPattern.controller;

import com.Feedback.StrategyPattern.strategy.ValidationException;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<String> handleValidation (ValidationException ve) {
        return ResponseEntity.badRequest().body(ve.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<String> illegalArgument(IllegalArgumentException iae){
        return ResponseEntity.badRequest().body(iae.getMessage());
    }

    public ResponseEntity<String> handleGeneric(Exception ex){
        return ResponseEntity.status(500).body("Der skete en uventet fejl");
    }





}
