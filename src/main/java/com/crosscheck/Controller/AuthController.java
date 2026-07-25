package com.crosscheck.Controller;

import com.crosscheck.dto.request.ChangePasswordRequest;
import com.crosscheck.dto.request.ForgotPasswordRequest;
import com.crosscheck.dto.request.LoginRequest;
import com.crosscheck.dto.request.RegisterRequest;
import com.crosscheck.dto.request.ResetPasswordRequest;
import com.crosscheck.dto.response.ApiResponse;
import com.crosscheck.dto.response.LoginResponse;
import com.crosscheck.dto.response.UserResponse;
import com.crosscheck.service.AuthService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    // ==========================================
    // Register
    // ==========================================
    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @Valid @RequestBody RegisterRequest request) {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.register(request));
    }

    // ==========================================
    // Login
    // ==========================================
    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @Valid @RequestBody LoginRequest request) {

        return ResponseEntity.ok(authService.login(request));
    }

    // ==========================================
    // Logout
    // ==========================================
    @PostMapping("/logout")
    public ResponseEntity<ApiResponse> logout(
            @RequestHeader(value = HttpHeaders.AUTHORIZATION,
                    required = false) String token) {

        return ResponseEntity.ok(authService.logout(token));
    }

    // ==========================================
    // Forgot Password
    // ==========================================
    @PostMapping("/forgot-password")
    public ResponseEntity<ApiResponse> forgotPassword(
            @Valid @RequestBody ForgotPasswordRequest request) {

        return ResponseEntity.ok(authService.forgotPassword(request));
    }

    // ==========================================
    // Reset Password
    // ==========================================
    @PostMapping("/reset-password")
    public ResponseEntity<ApiResponse> resetPassword(
            @Valid @RequestBody ResetPasswordRequest request) {

        return ResponseEntity.ok(authService.resetPassword(request));
    }

    // ==========================================
    // Change Password
    // ==========================================
    @PostMapping("/change-password")
    public ResponseEntity<ApiResponse> changePassword(
            @Valid @RequestBody ChangePasswordRequest request) {

        return ResponseEntity.ok(authService.changePassword(request));
    }

}