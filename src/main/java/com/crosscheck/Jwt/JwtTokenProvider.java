package com.crosscheck.Jwt;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.crosscheck.entity.User;

@Component
public class JwtTokenProvider {

    @Autowired
    private JwtService jwtService;

    /**
     * Generate JWT Token
     */
    public String generateToken(User user) {
        return jwtService.generateToken(user);
    }

    /**
     * Validate JWT Token
     */
    public boolean validateToken(String token) {
        return jwtService.validateToken(token);
    }

    /**
     * Validate JWT Token with UserDetails
     */
    public boolean validateToken(String token, UserDetails userDetails) {
        return jwtService.validateToken(token, userDetails);
    }

    /**
     * Extract Username (Email)
     */
    public String getUsername(String token) {
        return jwtService.extractUsername(token);
    }
}