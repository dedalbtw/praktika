package com.example.publishsystem.records;

import com.example.publishsystem.enums.UserRole;
import com.example.publishsystem.enums.UserStatus;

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
