package com.feedback.controller;

import com.feedback.model.Feedback;
import com.feedback.service.FeedbackService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/feedback")
@CrossOrigin
public class FeedbackController {

    private final FeedbackService service;

    public FeedbackController(FeedbackService service) {
        this.service = service;
    }

    @PostMapping
    public Feedback addFeedback(@RequestBody Feedback feedback) {
        return service.saveFeedback(feedback.getMessage());
    }

    @GetMapping
    public List<Feedback> getAllFeedback() {
        return service.getAll();
    }

    @GetMapping("/stats")
    public Map<String, Long> getStats() {

        List<Feedback> feedbacks = service.getAll();

        long NEGATIVE = feedbacks.stream()
                .filter(f -> "negative".equals(f.getSentiment()))
                .count();

        long BEST = feedbacks.stream()
                .filter(f -> "best".equals(f.getSentiment()))
                .count();

        long GOOD = feedbacks.stream()
                .filter(f -> "good".equals(f.getSentiment()))
                .count();

        long NEUTRAL = feedbacks.stream()
                .filter(f -> "neutral".equals(f.getSentiment()))
                .count();

        Map<String, Long> stats = new HashMap<>();
        stats.put("good", GOOD);
        stats.put("negative", NEGATIVE);
        stats.put("neutral", NEUTRAL);
        stats.put("best", BEST);

        return stats;
    }
}