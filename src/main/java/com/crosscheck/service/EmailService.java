package com.crosscheck.service;

public interface EmailService {

    /**
     * Send a password reset email.
     *
     * @param to Recipient email address
     * @param resetLink Password reset link
     */
    void sendPasswordResetEmail(String to, String resetLink);

    /**
     * Send a generic email.
     *
     * @param to Recipient email address
     * @param subject Email subject
     * @param body Email content
     */
    void sendEmail(String to, String subject, String body);

}