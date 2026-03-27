package com.Feedback.StrategyPattern.controller;

import com.Feedback.StrategyPattern.strategy.ValidationException;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public String handleValidation(ValidationException ve, Model model){
        model.addAttribute("type", "Valideringsfejl");
        model.addAttribute("errorMessage", ve.getMessage());
        return "error";
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleIllegalArgument(IllegalArgumentException iae, Model model){
        model.addAttribute("type", "Ugyldigt Argument");
        model.addAttribute("errorMessage", iae.getMessage());
        return "error";
    }

    @ExceptionHandler(Exception.class)
    public String handleGeneric(Exception ex, Model model){
        model.addAttribute("type", "Ukendt Fejl");
        model.addAttribute("errorMessage", "Der skete en uventet fejl");
        return "error";
    }





}
