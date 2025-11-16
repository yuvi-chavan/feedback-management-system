package com.example.FeedBackApplication.repository;

import com.example.FeedBackApplication.model.Feedback;

import com.example.FeedBackApplication.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface FeedbackRepository extends JpaRepository<Feedback, Long> {
    Optional<Feedback> findByUser(User user);
}
