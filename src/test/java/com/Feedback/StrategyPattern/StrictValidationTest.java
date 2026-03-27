package com.Feedback.StrategyPattern;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import com.Feedback.StrategyPattern.strategy.StrictValidationStrategy;
import com.Feedback.StrategyPattern.strategy.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class StrictValidationTest {
    private StrictValidationStrategy strategy;
    private RegisterUserModel minimumSuccessUser;

    //Username
    /**
     * Username must be 6 or more characters.
     * Username cannot contain whitespace.
     */

    //Email
    /**
     * Email must match the base idea of an email (regex)
     *
     * The parts in parenthesis below in the example are optional:
     * 'example' and 'yahoo' are one or more letters or numbers
     * '.au' have to be at least '.' period followed by at least 2 letters
     *
     * example(.more)@yahoo(.com).au
     *
     *
     * "^[_A-Za-z0-9+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$"
     */

    //Password
    /**
     * Password must be 10 or more characters.
     * Password must contain number
     * Password must contain letter.
     * Password cannot contain whitespace
     */

    @BeforeEach
    void setUp(){
        strategy = new StrictValidationStrategy();
        minimumSuccessUser = new RegisterUserModel(
                "123456",
                "1@1.aa",
                "a123456789");
    }

    @Test
    void strictValidation_minimumSuccessTest(){
        assertDoesNotThrow(()->strategy.validate(minimumSuccessUser));
    }


    //Username
    @Test
    void strictValidation_shouldThrowWhenUsernameTooShort(){
        minimumSuccessUser.setUsername("12345");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenUsernameContainsWhitespace(){
        minimumSuccessUser.setUsername("123 456");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }


    //Email
    @Test
    void strictValidation_shouldAcceptOptionalEmailParts(){
        minimumSuccessUser.setEmail("1.1@1.1.aa");
        assertDoesNotThrow(()-> strategy.validate(minimumSuccessUser));
    }


    @Test
    void strictValidation_shouldThrowWhenEmailNoLocalPart(){
        minimumSuccessUser.setEmail("@1.aa");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenEmailNoAtSign(){
        minimumSuccessUser.setEmail("11.aa");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenEmailNoDomainName(){
        minimumSuccessUser.setEmail("1@.aa");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenEmailNoPeriod(){
        minimumSuccessUser.setEmail("1@1aa");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenEmailTopLevelDomainTooShort(){
        minimumSuccessUser.setEmail("1@1.a");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }



    //Password
    @Test
    void strictValidation_shouldThrowWhenPasswordTooShort(){
        minimumSuccessUser.setPassword("a12345678");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenNotContainNumber(){
        minimumSuccessUser.setPassword("abcdefghij");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenNotContainLetter(){
        minimumSuccessUser.setPassword("1234567890");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }

    @Test
    void strictValidation_shouldThrowWhenContainWhitespace(){
        minimumSuccessUser.setPassword("a12345 6789");
        assertThrows(ValidationException.class, ()-> strategy.validate(minimumSuccessUser));
    }




}
