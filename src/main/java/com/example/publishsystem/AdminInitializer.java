package com.example.publishsystem;

import com.example.publishsystem.entity.UserEntity;
import com.example.publishsystem.enums.UserRole;
import com.example.publishsystem.enums.UserStatus;
import com.example.publishsystem.repository.UserRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class AdminInitializer implements CommandLineRunner {

    private final UserRepository userRepository;

    public AdminInitializer(UserRepository userRepository) {
        this.userRepository = userRepository;
    }


    @Override
    public void run(String... args) {

        if (userRepository.findByLogin("admin").isEmpty()) {

            UserEntity admin = new UserEntity(
                    null,
                    "admin",
                    "admin123",
                    "Administrator",
                    "admin@mail.com",
                    UserRole.ADMIN,
                    UserStatus.ACTIVE
            );

            userRepository.save(admin);
        }
    }
}
