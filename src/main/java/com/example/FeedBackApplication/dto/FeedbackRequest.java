package com.example.FeedBackApplication.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class FeedbackRequest {
    @NotBlank(message = "Message is required")
    private String message;
    // getter/setter
}
