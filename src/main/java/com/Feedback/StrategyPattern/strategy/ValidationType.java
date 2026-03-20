package com.Feedback.StrategyPattern.strategy;

// I really wanted this to be an Enum but...
// @Service("Constant") requires specifically a constant


public class ValidationType {
    // The @Service(ValidationType.SIMPLE) in SimpleValidationStrategy
    // and @Service(ValidationType.STRICT) in StrictValidationStrategy
    // both need a final String and an Enum can't return a constant with a toString() nor name()
    // method, so a this is the alternative

    public static final String SIMPLE = "SIMPLE";
    public static final String STRICT = "STRICT";
}
