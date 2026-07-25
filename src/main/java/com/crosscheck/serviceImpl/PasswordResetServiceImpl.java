package com.crosscheck.serviceImpl;

import org.springframework.stereotype.Service;

import com.crosscheck.dto.request.ForgotPasswordRequest;
import com.crosscheck.dto.request.ResetPasswordRequest;
import com.crosscheck.dto.response.ApiResponse;
import com.crosscheck.service.AuthService;
import com.crosscheck.service.PasswordResetService;

@Service
public class PasswordResetServiceImpl implements PasswordResetService {

    private final AuthService authService;

    public PasswordResetServiceImpl(AuthService authService) {
        this.authService = authService;
    }

    @Override
    public ApiResponse forgotPassword(ForgotPasswordRequest request) {
        return authService.forgotPassword(request);
    }

    @Override
    public ApiResponse resetPassword(ResetPasswordRequest request) {
        return authService.resetPassword(request);
    }
}