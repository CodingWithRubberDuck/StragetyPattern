package com.Feedback.StrategyPattern.controller;

import com.Feedback.StrategyPattern.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class RegisterController {
    private final UserService service;

    public RegisterController(UserService service){
        this.service = service;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }


    @GetMapping("/register")
    public String register(){
        return "register";
    }


    @PostMapping("/submit")
    public String submit(@RequestParam String validation, @RequestParam String username, @RequestParam String email, @RequestParam String password){
        service.validateRegister(validation, username, email, password);
        return "success";
    }




}
