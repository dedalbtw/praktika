package com.example.publishsystem.controller;

import com.example.publishsystem.entity.UserEntity;
import com.example.publishsystem.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {


    private final UserService service;


    public AuthController(UserService service) {
        this.service = service;
    }


    @PostMapping("/register")
    public UserEntity register(
            @RequestBody UserEntity user
    ) {
        return service.register(user);
    }


    @PostMapping("/login")
    public UserEntity login(
            @RequestParam String login,
            @RequestParam String password
    ) {
        return service.login(login, password);
    }

}
