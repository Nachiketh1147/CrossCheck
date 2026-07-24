package com.crosscheck.Util;

public final class Constants {

    private Constants() {
        // Prevent instantiation
    }

    // ==========================
    // JWT
    // ==========================
    public static final String AUTHORIZATION = "Authorization";
    public static final String BEARER = "Bearer ";
    public static final String TOKEN_PREFIX = "Bearer ";

    // ==========================
    // Roles
    // ==========================
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_HR = "HR";
    public static final String ROLE_RECRUITER = "RECRUITER";

    // ==========================
    // Authentication Messages
    // ==========================
    public static final String LOGIN_SUCCESS = "Login Successful";
    public static final String LOGOUT_SUCCESS = "Logout Successful";
    public static final String INVALID_CREDENTIALS = "Invalid Email or Password";
    public static final String USER_NOT_FOUND = "User Not Found";
    public static final String UNAUTHORIZED = "Unauthorized Access";
    public static final String TOKEN_EXPIRED = "JWT Token Expired";
    public static final String INVALID_TOKEN = "Invalid JWT Token";

    // ==========================
    // Password
    // ==========================
    public static final String PASSWORD_RESET_SUCCESS =
            "Password Reset Successfully";
    public static final String PASSWORD_RESET_EMAIL_SENT =
            "Password Reset Link Sent Successfully";

    // ==========================
    // API Endpoints
    // ==========================
    public static final String AUTH_API = "/api/auth";
    public static final String ADMIN_API = "/api/admin";
    public static final String HR_API = "/api/hr";
    public static final String RECRUITER_API = "/api/recruiter";

}