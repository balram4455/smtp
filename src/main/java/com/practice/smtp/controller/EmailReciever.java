package com.practice.smtp.controller;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class EmailReciever {
    private final EmailService emailService;
    public EmailReciever(EmailService emailService) {
        this.emailService = emailService;
    }
    @KafkaListener(topics = "email-topic", groupId = "email-group")
    public void receiveEmail(EmailRequest emailRequest) {
        emailService.sendEmail(emailRequest.getTo(), emailRequest.getSubject(), emailRequest.getBody()  );
    }
}
