package com.camtravel.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys; // 👈 Bunu ekledik
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey; // 👈 Bunu ekledik
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;

@Component
public class JwtUtil {

    // 1. GÜVENLİ ANAHTAR: Alt tire sorununu çözer.
    // En az 32 karakterli bir metin olmalı!
    private static final String SECRET_STRING = "bu_anahtar_cok_gizli_ve_en_az_32_karakter_olmalidir_2024";
    private static final SecretKey SECRET_KEY = Keys.hmacShaKeyFor(SECRET_STRING.getBytes(StandardCharsets.UTF_8));
    private static final long EXPIRATION_TIME = 1000 * 60 * 60 * 10; // 10 Saat

    // 2. TOKEN ÜRET
    public static String generateToken(String email, String role) {
        return Jwts.builder()
                .setSubject(email)
                .claim("role", role)
                .setIssuedAt(new Date(System.currentTimeMillis()))
                .setExpiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
                .signWith(SECRET_KEY, SignatureAlgorithm.HS256) // 👈 Burası güncellendi
                .compact();
    }

    // 3. TOKEN'DAN EMAIL ÇIKAR
    public static String extractEmail(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    // 4. TOKEN'DAN ROLÜ ÇIKAR
    public static String extractRole(String token) {
        Claims claims = extractAllClaims(token);
        return claims.get("role", String.class);
    }

    // 5. TOKEN GEÇERLİ Mİ?
    public static boolean validateToken(String token, String email) {
        final String extractedEmail = extractEmail(token);
        return (extractedEmail.equals(email) && !isTokenExpired(token));
    }

    private static boolean isTokenExpired(String token) {
        return extractClaim(token, Claims::getExpiration).before(new Date());
    }

    public static <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private static Claims extractAllClaims(String token) {
        return Jwts.parserBuilder() // 👈 parser() yerine parserBuilder() kullanıyoruz
                .setSigningKey(SECRET_KEY)
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}