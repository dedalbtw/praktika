package com.example.publishsystem;

public record User(
        Long id,
        String login,
        String password,
        String name,
        String email,
        UserRole role,
        UserStatus status
) {
}
