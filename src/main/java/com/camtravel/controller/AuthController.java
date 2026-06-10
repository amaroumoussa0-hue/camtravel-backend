package com.camtravel.controller;

import com.camtravel.dto.LoginRequest;
import com.camtravel.dto.LoginResponse;
import com.camtravel.dto.RegisterRequest;

import com.camtravel.entity.User;

import com.camtravel.repository.UserRepository;

import com.camtravel.service.EmailService;
import com.camtravel.service.UserService;

import org.springframework.http.ResponseEntity;

import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Optional;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UserService userService;

    private final UserRepository userRepository;

    private final EmailService emailService;

    private final PasswordEncoder passwordEncoder;

    public AuthController(
            UserService userService,
            UserRepository userRepository,
            EmailService emailService,
            PasswordEncoder passwordEncoder
    ) {
        this.userService = userService;
        this.userRepository = userRepository;
        this.emailService = emailService;
        this.passwordEncoder = passwordEncoder;
    }

    // =========================
    // LOGIN
    // =========================
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody LoginRequest request
    ) {

        // ✅ USER SERVICE LOGIN
        LoginResponse response =
                userService.login(
                        request.getEmail(),
                        request.getPassword()
                );

        // ✅ USER GETİR
        Optional<User> userOpt =
                userRepository.findByEmail(
                        request.getEmail()
                );

        if (userOpt.isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        User user = userOpt.get();

        // ✅ FULL LOGIN RESPONSE
        LoginResponse finalResponse =
                new LoginResponse(

                        response.getToken(),

                        user.getEmail(),

                        response.getRole(),

                        user.getFullName()
                );

        return ResponseEntity.ok(
                finalResponse
        );
    }

    // =========================
    // REGISTER
    // =========================
    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestBody RegisterRequest request
    ) {

        userService.registerUser(

                request.getFullName(),

                request.getEmail(),

                request.getPhone(),

                request.getPassword()
        );

        return ResponseEntity.ok(
                "Kayıt başarılı."
        );
    }

    // =========================
    // FORGOT PASSWORD
    // =========================
    @PostMapping("/forgot-password")
    public ResponseEntity<?> forgotPassword(
            @RequestParam String email
    ) {

        Optional<User> userOpt =
                userRepository.findByEmail(email);

        if (userOpt.isEmpty()) {

            return ResponseEntity.badRequest()
                    .body("E-posta bulunamadı.");
        }

        User user = userOpt.get();

        String token =
                String.valueOf(
                        (int) (
                                Math.random() * 900000
                        ) + 100000
                );

        user.setResetToken(token);

        user.setResetTokenExpiry(
                LocalDateTime.now()
                        .plusMinutes(15)
        );

        userRepository.save(user);

        // ✅ MAIL
        emailService.sendSimpleMail(

                email,

                "Şifre Sıfırlama",

                "Kodunuz: " + token
        );

        return ResponseEntity.ok(
                "Kod gönderildi."
        );
    }

    // =========================
    // RESET PASSWORD
    // =========================
    @PostMapping("/reset-password")
    public ResponseEntity<?> resetPassword(

            @RequestParam String token,

            @RequestParam String newPassword
    ) {

        Optional<User> userOpt =
                userRepository.findByResetToken(token);

        if (
                userOpt.isEmpty()
                        ||
                        userOpt.get()
                                .getResetTokenExpiry()
                                .isBefore(
                                        LocalDateTime.now()
                                )
        ) {

            return ResponseEntity.badRequest()
                    .body(
                            "Kod geçersiz veya süresi dolmuş."
                    );
        }

        User user = userOpt.get();

        user.setPasswordHash(
                passwordEncoder.encode(
                        newPassword
                )
        );

        user.setResetToken(null);

        userRepository.save(user);

        return ResponseEntity.ok(
                "Şifre başarıyla güncellendi."
        );
    }
}