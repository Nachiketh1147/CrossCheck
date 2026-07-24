package com.crosscheck.Util;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

@Component
public class EmailUtil {

    @Autowired
    private JavaMailSender mailSender;

    /**
     * Send Password Reset Email
     */
    public void sendPasswordResetEmail(String toEmail,
                                       String userName,
                                       String resetLink) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject("CrossCheck - Password Reset");

        message.setText(
                "Hello " + userName + ",\n\n"
                        + "We received a request to reset your password.\n\n"
                        + "Click the link below to reset your password:\n\n"
                        + resetLink
                        + "\n\nThis link will expire in 15 minutes."
                        + "\n\nIf you didn't request a password reset, please ignore this email."
                        + "\n\nRegards,\nCrossCheck Team");

        mailSender.send(message);
    }

    /**
     * Send Simple Email
     */
    public void sendEmail(String toEmail,
                          String subject,
                          String body) {

        SimpleMailMessage message = new SimpleMailMessage();

        message.setTo(toEmail);
        message.setSubject(subject);
        message.setText(body);

        mailSender.send(message);
    }
}