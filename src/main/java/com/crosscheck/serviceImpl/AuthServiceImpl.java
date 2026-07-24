package com.crosscheck.serviceImpl;



import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;


//import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;


import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;


import com.crosscheck.Jwt.JwtService;
import com.crosscheck.dto.request.ChangePasswordRequest;
import com.crosscheck.dto.request.ForgotPasswordRequest;
import com.crosscheck.dto.request.LoginRequest;
import com.crosscheck.dto.request.RegisterRequest;
import com.crosscheck.dto.request.ResetPasswordRequest;
import com.crosscheck.dto.response.ApiResponse;
import com.crosscheck.dto.response.LoginResponse;
import com.crosscheck.dto.response.UserResponse;
import com.crosscheck.entity.PasswordResetToken;
import com.crosscheck.entity.User;
import com.crosscheck.repository.PasswordResetTokenRepository;
import com.crosscheck.repository.UserRepository;
import com.crosscheck.service.AuthService;
import com.crosscheck.service.EmailService;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;

    private final PasswordResetTokenRepository passwordResetTokenRepository;

    private final PasswordEncoder passwordEncoder;

    private final AuthenticationManager authenticationManager;

    private final JwtService jwtService;

    private final EmailService emailService;

    public AuthServiceImpl(
            UserRepository userRepository,
            PasswordResetTokenRepository passwordResetTokenRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            JwtService jwtService,
            EmailService emailService) {

        this.userRepository = userRepository;
        this.passwordResetTokenRepository = passwordResetTokenRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.emailService = emailService;
    }

    // =====================================================
    // Register
    // =====================================================

    @Override
    public UserResponse register(RegisterRequest request) {
        return null;
    }

    // =====================================================
    // Login
    // =====================================================

    @Override
    public LoginResponse login(LoginRequest request) {
        return null;
    }

    // =====================================================
    // Forgot Password
    // =====================================================

    @Override
    public ApiResponse forgotPassword(ForgotPasswordRequest request) {
        return null;
    }

    // =====================================================
    // Reset Password
    // =====================================================

    @Override
    public ApiResponse resetPassword(ResetPasswordRequest request) {
        return null;
    }

    // =====================================================
    // Change Password
    // =====================================================

    @Override
    public ApiResponse changePassword(ChangePasswordRequest request) {
        return null;
    }

    // =====================================================
    // Logout
    // =====================================================

    @Override
    public ApiResponse logout(String token) {
        return null;
    }
}




@Override
public UserResponse register(RegisterRequest request) {

    // Check if email already exists
    if (userRepository.existsByEmail(request.getEmail())) {
        throw new RuntimeException("Email already exists.");
    }

    // Create new user
    User user = new User();
    user.setFullName(request.getFullName());
    user.setEmail(request.getEmail());
    user.setPassword(passwordEncoder.encode(request.getPassword()));
    user.setRole(request.getRole());

    // Default account status
    user.setEnabled(true);
    user.setAccountNonLocked(true);
    user.setAccountNonExpired(true);
    user.setCredentialsNonExpired(true);

    // Save user
    User savedUser = userRepository.save(user);

    // Convert Entity to Response DTO
     ponse = new UserResponse();
    response.setId(savedUser.getId());
    response.setFullName(savedUser.getFullName());
    response.setEmail(savedUser.getEmail());
    response.setRole(savedUser.getRole());
    response.setEnabled(savedUser.getEnabled());
    response.setAccountNonLocked(savedUser.getAccountNonLocked());
    response.setCreatedAt(savedUser.getCreatedAt());
    response.setUpdatedAt(savedUser.getUpdatedAt());

    return response;
}

@Override
public LoginResponse login(LoginRequest request) {

    // Authenticate user
    Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                    request.getEmail(),
                    request.getPassword()));

    // Get authenticated user
    UserDetails userDetails = (UserDetails) authentication.getPrincipal();

    // Generate JWT Token
    String token = jwtService.generateToken(userDetails);

    // Fetch user from database
    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found"));

    // Prepare response
    LoginResponse response = new LoginResponse();
    response.setToken(token);
    response.setTokenType("Bearer");
    response.setUserId(user.getId());
    response.setFullName(user.getFullName());
    response.setEmail(user.getEmail());
    response.setRole(user.getRole());

    return response;
}


@Override
public ApiResponse forgotPassword(ForgotPasswordRequest request) {

    // Find user by email
    User user = userRepository.findByEmail(request.getEmail())
            .orElseThrow(() -> new RuntimeException("User not found."));

    // Delete previous reset token if exists
    passwordResetTokenRepository.findByUser(user)
            .ifPresent(passwordResetTokenRepository::delete);

    // Generate unique token
    String token = UUID.randomUUID().toString();

    // Create password reset token
    PasswordResetToken resetToken = new PasswordResetToken();
    resetToken.setToken(token);
    resetToken.setUser(user);
    resetToken.setUsed(false);

    // Token expires in 30 minutes
    resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(30));

    // Save token
    passwordResetTokenRepository.save(resetToken);

    // Reset link
    String resetLink = "http://localhost:8080/api/auth/reset-password?token=" + token;

    // Send email
    emailService.sendPasswordResetEmail(user.getEmail(), resetLink);

    // Response
    return new ApiResponse(
            true,
            200,
            "Password reset link has been sent to your email.",
            null
    );
}

@Override
public ApiResponse resetPassword(ResetPasswordRequest request) {

    // Find token
    PasswordResetToken resetToken = passwordResetTokenRepository
            .findByToken(request.getToken())
            .orElseThrow(() -> new RuntimeException("Invalid password reset token."));

    // Check if token is already used
    if (Boolean.TRUE.equals(resetToken.getUsed())) {
        throw new RuntimeException("Password reset token has already been used.");
    }

    // Check if token has expired
    if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
        throw new RuntimeException("Password reset token has expired.");
    }

    // Validate passwords
    if (!request.getNewPassword().equals(request.getConfirmPassword())) {
        throw new RuntimeException("New password and confirm password do not match.");
    }

    // Get user
    User user = resetToken.getUser();

    // Encode new password
    user.setPassword(passwordEncoder.encode(request.getNewPassword()));

    // Save updated user
    userRepository.save(user);

    // Mark token as used
    resetToken.setUsed(true);
    passwordResetTokenRepository.save(resetToken);

    return new ApiResponse(
            true,
            200,
            "Password has been reset successfully.",
            null
    );
}


@Override
public ApiResponse changePassword(ChangePasswordRequest request) {

    // Get logged-in user's email
    Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    String email = authentication.getName();

    // Find user
    User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new RuntimeException("User not found."));

    // Check current password
    if (!passwordEncoder.matches(request.getCurrentPassword(), user.getPassword())) {
        throw new RuntimeException("Current password is incorrect.");
    }

    // Check new password and confirm password
    if (!request.getNewPassword().equals(request.getConfirmPassword())) {
        throw new RuntimeException("New password and confirm password do not match.");
    }

    // Encode new password
    user.setPassword(passwordEncoder.encode(request.getNewPassword()));

    // Save updated user
    userRepository.save(user);

    return new ApiResponse(
            true,
            200,
            "Password changed successfully.",
            null
    );
}



private UserResponse mapToUserResponse(User user) {

    UserResponse response = new UserResponse();

    response.setId(user.getId());
    response.setFullName(user.getFullName());
    response.setEmail(user.getEmail());
    response.setRole(user.getRole());
    response.setEnabled(user.getEnabled());
    response.setAccountNonLocked(user.getAccountNonLocked());
    response.setCreatedAt(user.getCreatedAt());
    response.setUpdatedAt(user.getUpdatedAt());

    return response;
}



private PasswordResetToken createPasswordResetToken(User user) {

    PasswordResetToken resetToken = new PasswordResetToken();

    resetToken.setUser(user);
    resetToken.setToken(UUID.randomUUID().toString());
    resetToken.setExpiryDate(LocalDateTime.now().plusMinutes(30));
    resetToken.setUsed(false);

    return resetToken;
}



private void validatePasswords(String newPassword, String confirmPassword) {

    if (!newPassword.equals(confirmPassword)) {
        throw new RuntimeException("New password and confirm password do not match.");
    }
}



private PasswordResetToken validateResetToken(String token) {

    PasswordResetToken resetToken = passwordResetTokenRepository
            .findByToken(token)
            .orElseThrow(() ->
                    new RuntimeException("Invalid password reset token."));

    if (Boolean.TRUE.equals(resetToken.getUsed())) {
        throw new RuntimeException("Password reset token has already been used.");
    }

    if (resetToken.getExpiryDate().isBefore(LocalDateTime.now())) {
        throw new RuntimeException("Password reset token has expired.");
    }

    return resetToken;
}
}

