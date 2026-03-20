package com.Feedback.StrategyPattern.strategy;

import com.Feedback.StrategyPattern.model.RegisterUserModel;

public interface RegisterValidationStrategy {
    void validate(RegisterUserModel rum);
}
