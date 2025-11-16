package com.example.FeedBackApplication.validator;

import com.example.FeedBackApplication.repository.UserRepository;
import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class UniqueEmailValidator implements ConstraintValidator<UniqueEmail, String> {

    private UserRepository repository;

    public UniqueEmailValidator(UserRepository repository) {
        this.repository = repository;
    }

    public boolean isValid(String email, ConstraintValidatorContext context){
        if(email == null)
            return false;
        return !repository.existsByEmail(email);
    }
}

