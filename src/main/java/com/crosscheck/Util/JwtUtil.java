package com.crosscheck.Util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.crosscheck.Jwt.JwtService;
import com.crosscheck.entity.User;

@Component
public class JwtUtil {

    @Autowired
    private JwtService jwtService;

    /**
     * Generate JWT Token
     */
    public String generateToken(User user) {
        return jwtService.generateToken(user);
    }

    /**
     * Extract Username (Email)
     */
    public String extractUsername(String token) {
        return jwtService.extractUsername(token);
    }

    /**
     * Validate JWT Token
     */
    public boolean validateToken(String token) {
        return jwtService.validateToken(token);
    }
}