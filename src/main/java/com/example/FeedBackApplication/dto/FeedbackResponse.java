package com.example.FeedBackApplication.dto;

import lombok.Data;

@Data
public class FeedbackResponse {
    private Long id;
    private String message;
    private String userEmail;

}
