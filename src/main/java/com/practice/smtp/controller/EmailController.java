package com.practice.smtp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailController {

    @Autowired
    private EmailProducer emailProducer;

    @PostMapping("/notify")
    public ResponseEntity<?>sendNotification(@RequestBody EmailRequest emailRequest){
        // Logic to send email using the provided emailRequest details
        // You can use JavaMailSender or any other email sending library here
        emailProducer.sendEmail(emailRequest);
        return ResponseEntity.ok("Email sent successfully");
    }
    
}
