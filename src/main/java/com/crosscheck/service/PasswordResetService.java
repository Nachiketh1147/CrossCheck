package com.crosscheck.service;

import com.crosscheck.dto.request.ForgotPasswordRequest;
import com.crosscheck.dto.request.ResetPasswordRequest;
import com.crosscheck.dto.response.ApiResponse;

public interface PasswordResetService {

    /**
     * Generate a password reset token and send a reset email.
     *
     * @param request Forgot password request
     * @return API response
     */
    ApiResponse forgotPassword(ForgotPasswordRequest request);

    /**
     * Reset the user's password using a valid reset token.
     *
     * @param request Reset password request
     * @return API response
     */
    ApiResponse resetPassword(ResetPasswordRequest request);

}