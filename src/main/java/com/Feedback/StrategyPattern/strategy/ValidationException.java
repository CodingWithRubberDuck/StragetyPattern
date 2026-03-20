package com.Feedback.StrategyPattern.strategy;

public class ValidationException extends RuntimeException {
    public ValidationException(String message) {
        super(message);
    }
}
