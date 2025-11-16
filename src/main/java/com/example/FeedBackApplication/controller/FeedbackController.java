package com.example.FeedBackApplication.controller;
import com.example.FeedBackApplication.dto.FeedbackRequest;
import com.example.FeedBackApplication.dto.FeedbackResponse;
import com.example.FeedBackApplication.model.Feedback;
import com.example.FeedBackApplication.model.User;
import com.example.FeedBackApplication.service.FeedbackService;
import com.example.FeedBackApplication.service.UserService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/feedback")
public class FeedbackController {

    private final FeedbackService feedbackService;
    private final UserService userService;

    public FeedbackController(FeedbackService feedbackService, UserService userService) {
        this.feedbackService = feedbackService;
        this.userService = userService;
    }

    // ✅ 1. Create new feedback (if not exist)
    @PostMapping("/add")
    public ResponseEntity<?> addFeedback(@Valid @RequestBody FeedbackRequest req, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        if (user == null) return ResponseEntity.status(404).body("User not found");

        Feedback saved = feedbackService.createFeedback(user, req.getMessage());
        return ResponseEntity.ok(toResponse(saved));
    }



    // ✅ 3. Edit existing feedback
    @PutMapping("/edit/{id}")
    public ResponseEntity<?> editFeedback(@PathVariable Long id,
                                          @Valid @RequestBody FeedbackRequest req,
                                          Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        if (user == null) return ResponseEntity.status(404).body("User not found");

        Feedback updated = feedbackService.updateFeedback(id, user, req.getMessage());
        return ResponseEntity.ok(toResponse(updated));
    }

    // ✅ 4. Delete feedback
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteFeedback(@PathVariable Long id, Authentication authentication) {
        String email = authentication.getName();
        User user = userService.findByEmail(email);
        if (user == null) return ResponseEntity.status(404).body("User not found");

        boolean deleted = feedbackService.deleteFeedback(id, user);
        if (!deleted) return ResponseEntity.status(403).body("You can only delete your own feedback or it doesn't exist");
        return ResponseEntity.ok("Feedback deleted successfully");
    }

    // ✅ 5. (Optional) View all feedbacks — can restrict to ADMIN
    @GetMapping("/all")
    public ResponseEntity<?> getAllFeedbacks() {
        List<FeedbackResponse> all = feedbackService.getAllFeedbacks()
                .stream().map(this::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(all);
    }

    // ✅ Utility Mapper
    private FeedbackResponse toResponse(Feedback fb) {
        FeedbackResponse resp = new FeedbackResponse();
        resp.setId(fb.getId());
        resp.setMessage(fb.getMessage());
        resp.setUserEmail(fb.getUser().getEmail());
        return resp;
    }
}

