package com.camtravel.security;

import com.camtravel.service.CustomUserDetailsService; // Kendi UserDetails servisiniz
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component // Spring'in bu filtreyi tanıması için
public class JwtFilter extends OncePerRequestFilter {

    @Autowired
    private CustomUserDetailsService userDetailsService;

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain)
            throws ServletException, IOException {

        final String authHeader = request.getHeader("Authorization");
        final String jwt;
        final String userEmail;

        // 1. Token kontrolü
        if (authHeader == null || !authHeader.startsWith("Bearer ")) {
            filterChain.doFilter(request, response);
            return;
        }

        jwt = authHeader.substring(7);
        try {
            userEmail = JwtUtil.extractEmail(jwt); // Token'dan maili çıkar

            // 2. Email var mı ve kullanıcı zaten giriş yapmış mı kontrolü
            if (userEmail != null && SecurityContextHolder.getContext().getAuthentication() == null) {

                // Veritabanından gerçek kullanıcı nesnesini yüklüyoruz
                UserDetails userDetails = this.userDetailsService.loadUserByUsername(userEmail);

                // 3. Token hala geçerli mi?
                if (JwtUtil.validateToken(jwt, userEmail)) {

                    // ✅ KRİTİK NOKTA: Sadece email değil, tüm 'userDetails' nesnesini veriyoruz
                    UsernamePasswordAuthenticationToken authToken = new UsernamePasswordAuthenticationToken(
                            userDetails,
                            null,
                            userDetails.getAuthorities()
                    );

                    authToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));

                    // 4. Spring Security Context'ine kaydet
                    SecurityContextHolder.getContext().setAuthentication(authToken);
                }
            }
        } catch (Exception e) {
            // Token hatalıysa sessizce devam et veya 401 logla
        }

        filterChain.doFilter(request, response);
    }
}