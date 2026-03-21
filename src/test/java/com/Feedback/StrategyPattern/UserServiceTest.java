package com.Feedback.StrategyPattern;

import com.Feedback.StrategyPattern.service.UserService;
import com.Feedback.StrategyPattern.strategy.ValidationException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    private UserService service;
}
