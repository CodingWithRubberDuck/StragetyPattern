package com.Feedback.StrategyPattern.model;

public class ValidationOption {
    private final String value;
    private String danishDisplay;

    public ValidationOption(String value, String danishDisplay){
        this.value = value;
        this.danishDisplay = danishDisplay;
    }

    public String getValue() {
        return value;
    }

    public String getDanishDisplay() {
        return danishDisplay;
    }
}
