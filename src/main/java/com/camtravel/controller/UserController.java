package com.camtravel.controller;

import com.camtravel.entity.User;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users") // Tüm kullanıcı işlemleri bu prefix ile başlar
public class UserController {

    @GetMapping("/profile")
    public ResponseEntity<?> getMyProfile(@AuthenticationPrincipal User currentUser) {
        // JwtFilter ve UserDetails entegrasyonu sayesinde currentUser dolu gelir
        if (currentUser == null) {
            return ResponseEntity.status(401).body("Giriş yapmalısınız.");
        }

        // Şifreyi güvenlik nedeniyle null set edip göndermek profesyonel bir yaklaşımdır
        currentUser.setPasswordHash(null);

        return ResponseEntity.ok(currentUser);
    }
}