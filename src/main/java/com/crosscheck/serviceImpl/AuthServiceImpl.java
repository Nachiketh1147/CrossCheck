package com.crosscheck.serviceImpl;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.crosscheck.dto.request.ChangePasswordRequest;

import com.crosscheck.dto.request.LoginRequest;

import com.crosscheck.Jwt.JwtService;
import com.crosscheck.dto.request.RegisterRequest;
import com.crosscheck.dto.response.UserResponse;
import com.crosscheck.entity.User;
import com.crosscheck.repository.PasswordResetTokenRepository;
import com.crosscheck.repository.UserRepository;
import com.crosscheck.service.AuthService;
import com.crosscheck.service.EmailService;

import java.time.LocalDateTime;
import java.util.UUID;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import com.crosscheck.dto.request.ForgotPasswordRequest;
import com.crosscheck.dto.request.ResetPasswordRequest;
import com.crosscheck.dto.response.ApiResponse;
import com.crosscheck.dto.response.LoginResponse;
import com.crosscheck.dto.response.LoginResponse;
import com.crosscheck.entity.PasswordResetToken;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;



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
    // Register User
    // =====================================================

    @Override
    public UserResponse register(RegisterRequest request) {

        // Check if email already exists
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("Email already exists.");
        }

        // Create User
        User user = new User();
        user.setFullName(request.getFullName());
        user.setEmail(request.getEmail());

        // Encrypt Password
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        // Set Role
        user.setRole(request.getRole());

        // Default Account Status
        user.setEnabled(true);
        user.setAccountNonLocked(true);
        user.setAccountNonExpired(true);
        user.setCredentialsNonExpired(true);

        // Save User
        User savedUser = userRepository.save(user);

        return mapToUserResponse(savedUser);
    }

    // =====================================================
    // Helper Method : Entity -> DTO
    // =====================================================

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
    
    
    
 // =====================================================
 // Login
 // =====================================================

 @Override
 public LoginResponse login(LoginRequest request) {

     // Authenticate user
     Authentication authentication = authenticationManager.authenticate(
             new UsernamePasswordAuthenticationToken(
                     request.getEmail(),
                     request.getPassword()));

     // Get authenticated user
     UserDetails userDetails = (UserDetails) authentication.getPrincipal();

     // Fetch user from database
     User user = userRepository.findByEmail(userDetails.getUsername())
             .orElseThrow(() -> new RuntimeException("User not found."));

     // Generate JWT Token
     String token = jwtService.generateToken(user);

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

 // =====================================================
 // Logout
 // =====================================================

 @Override
 public ApiResponse logout(String token) {

     /*
      * JWT is stateless.
      * Simply remove the token on the client side.
      * If required, implement a blacklist table for token invalidation.
      */

     return new ApiResponse(
             true,
             200,
             "Logout successful.",
             null
     );
 }
 
 
 
 
//=====================================================
//Forgot Password
//=====================================================

@Override
public ApiResponse forgotPassword(ForgotPasswordRequest request) {

  // Find user
  User user = userRepository.findByEmail(request.getEmail())
          .orElseThrow(() -> new RuntimeException("User not found."));

  // Delete previous reset token if exists
  passwordResetTokenRepository.findByUser(user)
          .ifPresent(passwordResetTokenRepository::delete);

  // Create new reset token
  PasswordResetToken resetToken = createPasswordResetToken(user);

  // Save token
  passwordResetTokenRepository.save(resetToken);

  // Reset Link
  String resetLink =
          "http://localhost:8080/api/auth/reset-password?token="
                  + resetToken.getToken();

  // Send email
  emailService.sendPasswordResetEmail(
          user.getEmail(),
          resetLink);

  return new ApiResponse(
          true,
          200,
          "Password reset link has been sent to your email.",
          null);
}

//=====================================================
//Reset Password
//=====================================================

@Override
public ApiResponse resetPassword(ResetPasswordRequest request) {

 // Validate token
 PasswordResetToken resetToken =
         validateResetToken(request.getToken());

 // Validate Passwords
 validatePasswords(
         request.getNewPassword(),
         request.getConfirmPassword());

 // Get user
 User user = resetToken.getUser();

 // Encode Password
 user.setPassword(
         passwordEncoder.encode(request.getNewPassword()));

 // Save User
 userRepository.save(user);

 // Mark Token Used
 resetToken.setUsed(true);

 passwordResetTokenRepository.save(resetToken);

 return new ApiResponse(
         true,
         200,
         "Password reset successfully.",
         null);
}

//=====================================================
//Create Password Reset Token
//=====================================================

private PasswordResetToken createPasswordResetToken(User user) {

 PasswordResetToken token =
         new PasswordResetToken();

 token.setUser(user);
 token.setToken(UUID.randomUUID().toString());
 token.setExpiryDate(
         LocalDateTime.now().plusMinutes(30));
 token.setUsed(false);

 return token;
}



//=====================================================
//Validate Passwords
//=====================================================

private void validatePasswords(
     String newPassword,
     String confirmPassword) {

 if (!newPassword.equals(confirmPassword)) {

     throw new RuntimeException(
             "New password and confirm password do not match.");
 }
 
}

//=====================================================
//Validate Reset Token
//=====================================================

private PasswordResetToken validateResetToken(String token) {

 PasswordResetToken resetToken =
         passwordResetTokenRepository.findByToken(token)
                 .orElseThrow(() ->
                         new RuntimeException(
                                 "Invalid password reset token."));

 if (resetToken.isUsed()) {

     throw new RuntimeException(
             "Password reset token has already been used.");
 }

 if (resetToken.isExpired()) {

     throw new RuntimeException(
             "Password reset token has expired.");
 }

 return resetToken;
}


//=====================================================
//Change Password
//=====================================================

@Override
public ApiResponse changePassword(ChangePasswordRequest request) {

 // Get logged-in user
 Authentication authentication =
         SecurityContextHolder.getContext().getAuthentication();

 String email = authentication.getName();

 // Find user
 User user = userRepository.findByEmail(email)
         .orElseThrow(() ->
                 new RuntimeException("User not found."));

 // Verify current password
 if (!passwordEncoder.matches(
         request.getCurrentPassword(),
         user.getPassword())) {

     throw new RuntimeException(
             "Current password is incorrect.");
 }

 // Validate new password
 validatePasswords(
         request.getNewPassword(),
         request.getConfirmPassword());

 // Prevent using the same password
 if (passwordEncoder.matches(
         request.getNewPassword(),
         user.getPassword())) {

     throw new RuntimeException(
             "New password cannot be the same as the current password.");
 }

 // Encode and save password
 user.setPassword(
         passwordEncoder.encode(request.getNewPassword()));

 userRepository.save(user);

 return new ApiResponse(
         true,
         200,
         "Password changed successfully.",
         null);
}











}