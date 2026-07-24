package com.crosscheck.service;

import com.crosscheck.dto.request.ChangePasswordRequest;
import com.crosscheck.dto.request.ForgotPasswordRequest;
import com.crosscheck.dto.request.LoginRequest;
import com.crosscheck.dto.request.RegisterRequest;
import com.crosscheck.dto.request.ResetPasswordRequest;
import com.crosscheck.dto.response.ApiResponse;
import com.crosscheck.dto.response.LoginResponse;
import com.crosscheck.dto.response.UserResponse;

public interface AuthService {

    UserResponse register(RegisterRequest request);

    LoginResponse login(LoginRequest request);

    ApiResponse forgotPassword(ForgotPasswordRequest request);

    ApiResponse resetPassword(ResetPasswordRequest request);

    ApiResponse changePassword(ChangePasswordRequest request);

    ApiResponse logout(String token);
}