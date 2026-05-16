package com.project.emailapi.service;

import lombok.RequiredArgsConstructor;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class EmailService {

    private final JavaMailSender mailSender;

    public void sendEmail(String to, String subject, String body) {

        try {
            SimpleMailMessage message = new SimpleMailMessage();

            // ✅ IMPORTANT: sender email (must match application.properties)
            message.setFrom("psarannov@gmail.com");

            message.setTo(to);
            message.setSubject(subject);
            message.setText(body);

            mailSender.send(message);

        } catch (Exception e) {
            e.printStackTrace(); // helps debug if error occurs
            throw new RuntimeException("Email sending failed: " + e.getMessage());
        }
    }
}