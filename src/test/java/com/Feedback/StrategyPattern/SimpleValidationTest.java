package com.Feedback.StrategyPattern;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import com.Feedback.StrategyPattern.strategy.SimpleValidationStrategy;
import com.Feedback.StrategyPattern.strategy.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class SimpleValidationTest {
    private SimpleValidationStrategy strategy;
    private RegisterUserModel minimumSuccessUser;

    //Username must be at least 3 characters or more
    //Email must include '@'
    //Password must be at least 6 characters or more

    @BeforeEach
    void setUp(){
        strategy = new SimpleValidationStrategy();
        minimumSuccessUser = new RegisterUserModel(
                "bob",
                "@",
                "passed");
    }

    @Test
    void simpleValidation_minimumSuccessTest(){
        assertDoesNotThrow(()->strategy.validate(minimumSuccessUser));
    }

    @Test
    void simpleValidation_shouldThrowWhenTooShortUsername(){
        minimumSuccessUser.setUsername("bo");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void simpleValidation_shouldThrowWhenNoEmailSymbolAkaAtSign(){
        minimumSuccessUser.setEmail("d");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void simpleValidation_shouldThrowWhenTooShortPassword(){
        minimumSuccessUser.setEmail("passe");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

}
