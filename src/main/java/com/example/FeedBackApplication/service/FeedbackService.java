package com.example.FeedBackApplication.service;

import com.example.FeedBackApplication.model.Feedback;
import com.example.FeedBackApplication.model.User;
import com.example.FeedBackApplication.repository.FeedbackRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository feedbackRepo;

    public FeedbackService(FeedbackRepository feedbackRepo) {
        this.feedbackRepo = feedbackRepo;
    }

    public Feedback createFeedback(User user, String message) {
        Feedback fb = new Feedback();
        fb.setUser(user);
        fb.setMessage(message);
        return feedbackRepo.save(fb);
    }

    public Feedback getByUser(User user) {
        return feedbackRepo.findByUser(user).orElse(null);
    }

    public Feedback updateFeedback(Long id, User user, String message) {
        Feedback fb = feedbackRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Feedback not found"));
        if (!fb.getUser().getId().equals(user.getId())) {
            throw new RuntimeException("Not authorized to edit this feedback");
        }
        fb.setMessage(message);
        return feedbackRepo.save(fb);
    }

    public boolean deleteFeedback(Long id, User user) {
        return feedbackRepo.findById(id).map(fb -> {
            if (fb.getUser().getId().equals(user.getId())) {
                feedbackRepo.delete(fb);
                return true;
            }
            return false;
        }).orElse(false);
    }

    public List<Feedback> getAllFeedbacks() {
        return feedbackRepo.findAll();
    }
}
