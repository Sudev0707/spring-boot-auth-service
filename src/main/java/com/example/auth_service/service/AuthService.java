package com.example.auth_service.service;

import com.example.auth_service.dto.RegisterRequest;
import com.example.auth_service.entity.Role;
import com.example.auth_service.entity.User;
import com.example.auth_service.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public String register(RegisterRequest request) {
        // 1. Check if user exists
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            return "Error: Username already exists!";
        }

        // 2. Build the user and hash the password
        User user = User.builder()
                .username(request.getUsername())
                .email(request.getEmail())
                .password(passwordEncoder.encode(request.getPassword()))
                .roles(Set.of(Role.USER))
                .build();

        // 3. Save to database
        userRepository.save(user);
        return "User registered successfully!";
    }
}


// =====================================================================
// FILE PURPOSE: AuthService.java
// This file contains the core business logic for user authentication.
// It is responsible for:
// 1. Checking if a username is already taken.
// 2. Hashing the raw password using BCrypt before saving.
// 3. Assigning the default "USER" role to new accounts.
// 4. Saving the user to the database via UserRepository.
// =====================================================================