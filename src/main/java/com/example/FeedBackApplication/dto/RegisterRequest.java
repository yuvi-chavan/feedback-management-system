package com.example.FeedBackApplication.dto;

import com.example.FeedBackApplication.validator.UniqueEmail;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class RegisterRequest {
    @NotBlank(message = "Name is Required")
    private String name;

    @Email(message = "Email In Invalid Format")
    @NotBlank(message = "Email is required!")
//    @UniqueEmail
    private String email;
    @NotBlank(message = "Paasword should be of 6 size atleast")
    @Size(min = 6)
    private String password;
    // getters & setters
}
