package com.camtravel.repository;

import com.camtravel.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {

    // ✅ Giriş işlemleri (Login) için e-posta ile kullanıcıyı bulur
    Optional<User> findByEmail(String email);

    // ✅ Şifre sıfırlama (Reset Password) için token ile kullanıcıyı bulur
    Optional<User> findByResetToken(String resetToken);
}