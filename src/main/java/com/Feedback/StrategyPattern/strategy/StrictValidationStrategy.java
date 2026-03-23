package com.Feedback.StrategyPattern.strategy;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import org.springframework.stereotype.Component;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Component(ValidationType.STRICT)
public class StrictValidationStrategy implements RegisterValidationStrategy{
    private Pattern emailPattern;

    @Override
    public void validate(RegisterUserModel rum){
        validateUsername(rum.getUsername());
        validateEmail(rum.getEmail());
        validatePassword(rum.getPassword());
    }

    private void validateUsername(String username){
        final int MIN_USERNAME = 6;
        //Pattern Regex checks if there is one or more white spaces.
        // (this should be safer against most kinds of whitespaces rather than just the standard space which can be achieved with contains(" ") )
        if (username == null || username.length()<MIN_USERNAME){
            throw new ValidationException("Den strenge validering kræver mindst " + MIN_USERNAME + " tegn i brugernavnet.");
        } else if (Pattern.matches(".*\\s.*", username)) {
            throw new ValidationException("Den strenge validering kan ikke indeholde mellemrum i brugernavnet");
        }
    }


    private void validateEmail(String email){
        if (email == null){
            throw new ValidationException("Den strenge validering tillader ikke at komme udenom at bruge én email");
        }
        // Regex below to check for Local part, '@' symbol, and one or two Tld (.com .au .net)
        // example.more@yahoo.com.au
        final String EMAIL_REGEX = "^[_A-Za-z0-9+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        // ^                    Start of the line
        // [_A-Za-z0-9+]+       Contains one or more of any of the characters in the specified intervals (brackets)
        // (                    Marks the start of a group (group 1)
        // \\.[_A-Za-z0-9-]+    Needs a dot/period followed by one or more of the specified characters in the interval (brackets)
        // )*                   Marks the end of a group (group 1) and marks it as OPTIONAL
        // @                    Must contain the symbol '@'
        // [A-Za-z0-9-]+        Followed by one or more specified characters in the specified intervals (brackets)
        // (                    Marks the start of a group (group 2)
        // \\.[A-Za-z0-9]+      Needs a dot/period followed by one or more of the specified characters in the interval (brackets)
        // )*                   Marks the end of a group (group 2) and marks it as OPTIONAL
        // (                    Marks the start of a group (group 3)
        // \\.[A-Za-z]{2,}      Needs a dot/period followed by at least 2 or more characters of the specified ones (brackets)
        // )                    Marks the end of a group (group 3)
        // $                    End of the line

        //Sets up the pattern if it hasn't been done
        if (emailPattern == null){
            emailPattern = Pattern.compile(EMAIL_REGEX);
        }
        Matcher matcher = emailPattern.matcher(email);
        if (!matcher.matches()){
            throw new ValidationException("Den strenge validering kræver en reel email, f.eks. localpart@domain.com");
        }
    }


    private void validatePassword(String password){
        final int MIN_PASSWORD = 10;
        if (password == null || password.length()<MIN_PASSWORD){
            throw new ValidationException("Den strenge validering kræver mindst " + MIN_PASSWORD + " tegn i kodeordet.");
            //Checks for whitespaces
        } else if (Pattern.matches(".*\\s.*", password)) {
            throw new ValidationException("Den strenge validering kan ikke indeholde mellemrum i kodeordet");
            //Checks if there is 1 or more numbers
        } else if (!(Pattern.matches(".*\\d.*", password))) {
            throw new ValidationException("Den strenge validering kræver tal i kodeordet");
            //and if there are at least 1 letter
        } else if (!checkStringContainsLetter(password)) {
            throw new ValidationException("Den strenge validering kræver bogstaver i kodeordet");
        }
    }


    // I tried for too long to accomplish this with REGEX, but it genuinely was just not worth it
    private boolean checkStringContainsLetter(String password){
        for (int i = 0; i < password.length(); i++){
            if (Character.isLetter(password.charAt(i))){
                return true;
            }
        }
        return false;
    }
}
