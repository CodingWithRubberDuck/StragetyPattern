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
        //Username Validation
        final int MIN_USERNAME = 6;
        String username = rum.getUsername();
        //Pattern Regex checks if there is one or more white spaces.
        // (this should be safer against most kinds of whitespaces rather than just the standard space which can be achieved with contains(" ") )
        if (username.length()<MIN_USERNAME){
            throw new ValidationException("Den strenge validering kræver mindst " + MIN_USERNAME + " tegn i brugernavnet.");
        } else if (Pattern.matches("\\s+", username)) {
            throw new ValidationException("Den strenge validering kan ikke indeholde mellemrum i brugernavnet");
        }
        //Email Validation

        // Regex below to check for Local part, '@' symbol, and one or two Tld (.com .au .net)
        // example.more@yahoo.com.au
        final String EMAIL_REGEX = "^[_A-Za-z0-9+]+(\\.[_A-Za-z0-9-]+)*@[A-Za-z0-9-]+(\\.[A-Za-z0-9]+)*(\\.[A-Za-z]{2,})$";
        // ^                    Start of the line
        // [_A-Za-z0-9+]+     Contains one or more of any of the characters in the specified intervals (brackets)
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
        String email = rum.getEmail();
        Matcher matcher = emailPattern.matcher(email);
        if (!matcher.matches()){
            throw new ValidationException("Den strenge validering kræver en reel email, f.eks. localpart@domain.com");
        }

        //Password Validation
        final int MIN_PASSWORD = 10;
        String password = rum.getPassword();
        if (password.length()<MIN_PASSWORD){
            throw new ValidationException("Den strenge validering kræver mindst " + MIN_PASSWORD + " tegn i kodeordet.");
        } else if (Pattern.matches("\\s+", password)) {
            throw new ValidationException("Den strenge validering kan ikke indeholde mellemrum i kodeordet");
            //If both aren't true, throw an exception
            //Checks if there is 1 or more letters and if there are 1 or more numbers
        } else if (!(Pattern.matches("\\d+", password))) {
            throw new ValidationException("Den strenge validering kræver tal i kodeordet");
        } else if (!(Pattern.matches("\\w+", password))) {
            throw new ValidationException("Den strenge validering kræver bogstaver i kodeordet");
        }


    }
}
