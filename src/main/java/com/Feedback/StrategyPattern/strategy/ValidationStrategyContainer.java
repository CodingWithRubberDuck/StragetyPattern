package com.Feedback.StrategyPattern.strategy;

import org.springframework.stereotype.Component;

import java.util.Map;

@Component
public class ValidationStrategyContainer {
    private final Map<String, RegisterValidationStrategy> validationStrategies;

    public ValidationStrategyContainer(Map<String, RegisterValidationStrategy> validationStrategies){
        this.validationStrategies = validationStrategies;
    }

    public RegisterValidationStrategy get(String strategyType){
        RegisterValidationStrategy strategy = validationStrategies.get(strategyType);
        if (strategy == null){
            throw new IllegalArgumentException("Denne validerings protokol for at registrere eksisterer ikke");
        }
        return strategy;
    }
}
