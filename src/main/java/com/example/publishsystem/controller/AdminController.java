package com.example.publishsystem.controller;

import com.example.publishsystem.entity.UserEntity;
import com.example.publishsystem.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")
public class AdminController {


    private final UserService userService;


    public AdminController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping("/users/{id}/block")
    public UserEntity blockUser(
            @PathVariable Long id
    ) {
        return userService.blockUser(id);
    }


    @PostMapping("/users/{id}/unblock")
    public UserEntity unblockUser(
            @PathVariable Long id
    ) {
        return userService.unblockUser(id);
    }
}
