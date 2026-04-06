package com.practice.smtp.controller;

import lombok.Data;

@Data
public class EmailRequest {
    private String to;
    private String subject;
    private String body;
    private String from;
    private Attachment attachment;
}
