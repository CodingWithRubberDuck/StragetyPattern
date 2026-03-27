package com.Feedback.StrategyPattern.service;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import com.Feedback.StrategyPattern.model.ValidationOption;
import com.Feedback.StrategyPattern.strategy.RegisterValidationStrategy;
import com.Feedback.StrategyPattern.strategy.ValidationStrategyContainer;
import com.Feedback.StrategyPattern.strategy.ValidationType;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserService {
    private final ValidationStrategyContainer strategyContainer;

    public UserService(ValidationStrategyContainer strategyContainer){
        this.strategyContainer = strategyContainer;
    }


    public void validateRegister(String validationType, RegisterUserModel user){
        RegisterValidationStrategy strategy = strategyContainer.get(validationType);
        strategy.validate(user);
    }

    public List<ValidationOption> getValidationOptions(){
        List<ValidationOption> options = new ArrayList<>();
        options.add(new ValidationOption(ValidationType.SIMPLE, "Simpel"));
        options.add(new ValidationOption(ValidationType.STRICT, "Streng"));
        return options;
    }





}
