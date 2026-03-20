package com.Feedback.StrategyPattern.service;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import com.Feedback.StrategyPattern.strategy.RegisterValidationStrategy;
import com.Feedback.StrategyPattern.strategy.ValidationStrategyContainer;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class UserService {
    private final ValidationStrategyContainer strategyContainer;

    public UserService(ValidationStrategyContainer strategyContainer){
        this.strategyContainer = strategyContainer;
    }


    public void validateRegister(String validationType, String username, String email, String password){
        RegisterValidationStrategy strategy = strategyContainer.get(validationType);
        strategy.validate(new RegisterUserModel(username, email, password));
    }





}
