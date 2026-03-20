package com.Feedback.StrategyPattern.strategy;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import org.springframework.stereotype.Service;

@Service(ValidationType.SIMPLE)
public class SimpleValidationStrategy implements RegisterValidationStrategy{

    @Override
    public void validate(RegisterUserModel rum) {
        //Username Validation
        final int MIN_USERNAME = 3;
        String username = rum.getUsername();
        if (username.length()<MIN_USERNAME){
            throw new ValidationException("Den simple validering kræver mindst " + MIN_USERNAME + " tegn i brugernavnet.");
        }
        //Email Validation
        String email = rum.getEmail();
        if (!email.contains("@")){
            throw new ValidationException("Den simple validering kræver '@' i email.");
        }

        //Password Validation
        final int MIN_PASSWORD = 6;
        String password = rum.getPassword();
        if (password.length()<MIN_PASSWORD){
            throw new ValidationException("Den simple validering kræver mindst " + MIN_PASSWORD + " tegn i kodeordet.");
        }
    }
}
