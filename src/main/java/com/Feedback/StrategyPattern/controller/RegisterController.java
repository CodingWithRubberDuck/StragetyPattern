package com.Feedback.StrategyPattern.controller;

import com.Feedback.StrategyPattern.model.RegisterUserModel;
import com.Feedback.StrategyPattern.service.UserService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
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
    public String register(Model model){
        model.addAttribute("user", new RegisterUserModel());
        return "register";
    }


    @PostMapping("/submit")
    public String submit(@ModelAttribute("user") RegisterUserModel user,
                         @RequestParam String validation){
        service.validateRegister(validation, user);
        return "success";
    }




}
