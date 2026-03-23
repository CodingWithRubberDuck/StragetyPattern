package com.Feedback.StrategyPattern.strategy;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import org.springframework.stereotype.Service;

@Service(ValidationType.SIMPLE)
public class SimpleValidationStrategy implements RegisterValidationStrategy{

    @Override
    public void validate(RegisterUserModel rum) {
        validateUsername(rum.getUsername());
        validateEmail(rum.getEmail());
        validatePassword(rum.getPassword());
    }

    private void validateUsername(String username){
        final int MIN_USERNAME = 3;
        if (username == null || username.length() < MIN_USERNAME){
            throw new ValidationException("Den simple validering kræver mindst " + MIN_USERNAME + " tegn i brugernavnet.");
        }
    }


    private void validateEmail(String email){
        if (email == null){
            throw new ValidationException("Den simple validering kræver en udfyldt email");
        } else if (!email.contains("@")){
            throw new ValidationException("Den simple validering kræver '@' i email.");
        }
    }

    private void validatePassword(String password){
        final int MIN_PASSWORD = 6;
        if (password == null || password.length()<MIN_PASSWORD){
            throw new ValidationException("Den simple validering kræver mindst " + MIN_PASSWORD + " tegn i kodeordet.");
        }
    }
}
