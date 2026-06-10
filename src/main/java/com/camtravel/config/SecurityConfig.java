package com.camtravel.config;

import com.camtravel.security.JwtFilter;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import org.springframework.http.HttpMethod;

import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;

import org.springframework.security.config.http.SessionCreationPolicy;

import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import org.springframework.web.cors.CorsConfiguration;
import org.springframework.web.cors.CorsConfigurationSource;
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

import java.util.Arrays;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity
public class SecurityConfig {

    // =========================
    // PASSWORD ENCODER
    // =========================
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // =========================
    // JWT FILTER
    // =========================
    @Bean
    public JwtFilter jwtFilter() {
        return new JwtFilter();
    }

    // =========================
    // SECURITY FILTER
    // =========================
    @Bean
    public SecurityFilterChain securityFilterChain(
            HttpSecurity http
    ) throws Exception {

        http

                // CORS
                .cors(cors ->
                        cors.configurationSource(
                                corsConfigurationSource()
                        )
                )

                // CSRF OFF
                .csrf(csrf -> csrf.disable())

                // SESSIONLESS
                .sessionManagement(session ->
                        session.sessionCreationPolicy(
                                SessionCreationPolicy.STATELESS
                        )
                )

                // HTTP BASIC OFF
                .httpBasic(httpBasic ->
                        httpBasic.disable()
                )

                // FORM LOGIN OFF
                .formLogin(form ->
                        form.disable()
                )

                // AUTH RULES
                .authorizeHttpRequests(auth -> auth

                        // =========================
                        // AUTH
                        // =========================
                        .requestMatchers(
                                "/api/auth/**")

                        .permitAll()
                        .requestMatchers(
                                "/api/send-ticket"
                        ).permitAll()
                        // =========================
                        // SWAGGER
                        // =========================
                        .requestMatchers(
                                "/v3/api-docs/**",
                                "/swagger-ui/**",
                                "/swagger-ui.html"
                        ).permitAll()

                        // =========================
                        // TOURS
                        // =========================
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/tours/**"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.POST,
                                "/api/tours/**"
                        ).permitAll()

                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/tours/**"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.DELETE,
                                "/api/tours/**"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.PUT,
                                "/api/bookings/**"
                        ).permitAll()
                        .requestMatchers(
                                HttpMethod.GET,
                                "/api/bookings/**"
                        ).permitAll()

                        // =========================
                        // CHAT
                        // =========================
                        .requestMatchers(
                                "/api/chat/**"
                        ).permitAll()

                        // =========================
                        // PAYMENT + BOOKING
                        // 🔥 EN ÖNEMLİ SATIR
                        // =========================
                        .requestMatchers(
                                "/api/bookings/pay-and-book"
                        ).permitAll()

                        // =========================
                        // ADMIN
                        // =========================
                        .requestMatchers(
                                "/api/admin/**"
                        ).permitAll()

                        // =========================
                        // EVERYTHING ELSE
                        // =========================
                        .anyRequest().authenticated()
                )

                // JWT FILTER
                .addFilterBefore(
                        jwtFilter(),
                        UsernamePasswordAuthenticationFilter.class
                );

        return http.build();
    }

    // =========================
    // CORS CONFIG
    // =========================
    @Bean
    public CorsConfigurationSource corsConfigurationSource() {

        CorsConfiguration configuration =
                new CorsConfiguration();

        configuration.setAllowedOrigins(
                Arrays.asList("*")
        );

        configuration.setAllowedMethods(
                Arrays.asList(
                        "GET",
                        "POST",
                        "PUT",
                        "DELETE",
                        "OPTIONS"
                )
        );

        configuration.setAllowedHeaders(
                Arrays.asList(
                        "Authorization",
                        "Content-Type"
                )
        );

        UrlBasedCorsConfigurationSource source =
                new UrlBasedCorsConfigurationSource();

        source.registerCorsConfiguration(
                "/**",
                configuration
        );

        return source;
    }
}