package com.practice.smtp.controller;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class EmailProducer {

    private final KafkaTemplate<String, EmailRequest> kafkaTemplate;

    public EmailProducer(KafkaTemplate<String, EmailRequest> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEmail(EmailRequest emailRequest) {
        kafkaTemplate.send("email-topic", emailRequest);
    }
}
