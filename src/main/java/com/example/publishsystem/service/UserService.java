package com.example.publishsystem.service;

import com.example.publishsystem.entity.UserEntity;
import com.example.publishsystem.repository.UserRepository;
import com.example.publishsystem.enums.UserRole;
import com.example.publishsystem.enums.UserStatus;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;


    public UserService(UserRepository repository) {
        this.repository = repository;
    }


    public UserEntity register(UserEntity user) {

        if (repository.findByLogin(user.getLogin()).isPresent()) {
            throw new IllegalArgumentException(
                    "Login already exists"
            );
        }

        user.setRole(UserRole.USER);
        user.setStatus(UserStatus.ACTIVE);

        return repository.save(user);
    }


    public UserEntity login(
            String login,
            String password
    ) {

        UserEntity user = repository.findByLogin(login)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "User not found"
                        )
                );


        if (!user.getPassword().equals(password)) {
            throw new IllegalArgumentException(
                    "Wrong password"
            );
        }


        return user;
    }

    public UserEntity blockUser(Long userId) {

        UserEntity user = repository.findById(userId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "User not found"
                        )
                );

        if (user.getRole() == UserRole.ADMIN) {
            throw new IllegalStateException(
                    "Cannot block admin"
            );
        }

        user.setStatus(UserStatus.BLOCKED);
        return repository.save(user);
    }

    public UserEntity unblockUser(Long userId) {

        UserEntity user = repository.findById(userId)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "User not found"
                        )
                );


        user.setStatus(UserStatus.ACTIVE);

        return repository.save(user);
    }

}
