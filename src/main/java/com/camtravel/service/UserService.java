package com.camtravel.service;

import com.camtravel.dto.LoginResponse;

import com.camtravel.entity.Role;
import com.camtravel.entity.User;

import com.camtravel.repository.RoleRepository;
import com.camtravel.repository.UserRepository;

import com.camtravel.security.JwtUtil;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserService {

    private final UserRepository userRepository;

    private final RoleRepository roleRepository;

    private final PasswordEncoder passwordEncoder;

    public UserService(

            UserRepository userRepository,

            RoleRepository roleRepository,

            PasswordEncoder passwordEncoder

    ) {

        this.userRepository = userRepository;

        this.roleRepository = roleRepository;

        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // REGISTER
    // =========================
    public User registerUser(

            String fullName,

            String email,

            String phone,

            String rawPassword

    ) {

        // EMAIL CHECK
        if (
                userRepository.findByEmail(email)
                        .isPresent()
        ) {

            throw new RuntimeException(
                    "Email already exists!"
            );
        }

        // ROLE
        Role roleAdmin =
                roleRepository.findByName(
                                "ROLE_ADMIN"
                        )
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "ROLE_ADMIN not found!"
                                )
                        );

        // USER
        User user = new User();

        user.setId(
                UUID.randomUUID()
        );

        user.setFullName(
                fullName
        );

        user.setEmail(
                email
        );

        user.setPhone(
                phone
        );

        // PASSWORD HASH
        user.setPasswordHash(
                passwordEncoder.encode(
                        rawPassword
                )
        );

        // ROLE
        user.setRole(
                roleAdmin
        );

        return userRepository.save(
                user
        );
    }

    // =========================
    // LOGIN
    // =========================
    public LoginResponse login(

            String email,

            String password

    ) {

        // USER
        User user =
                userRepository.findByEmail(email)
                        .orElseThrow(
                                () -> new RuntimeException(
                                        "User not found!"
                                )
                        );

        // PASSWORD CHECK
        if (
                !passwordEncoder.matches(
                        password,
                        user.getPasswordHash()
                )
        ) {

            throw new RuntimeException(
                    "Invalid password!"
            );
        }

        // ROLE
        String userRole =
                user.getRole().getName();

        // JWT
        String token =
                JwtUtil.generateToken(
                        user.getEmail(),
                        userRole
                );

        // ✅ LOGIN RESPONSE
        return new LoginResponse(

                token,

                user.getEmail(),

                userRole,

                // 🔥 FULL NAME
                user.getFullName()
        );
    }
}