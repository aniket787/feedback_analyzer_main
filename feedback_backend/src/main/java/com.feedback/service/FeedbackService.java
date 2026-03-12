package com.feedback.service;

import com.feedback.model.Feedback;
import com.feedback.repository.FeedbackRepository;
import com.feedback.util.SentimentAnalyzer;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    private final FeedbackRepository repository;

    public FeedbackService(FeedbackRepository repository) {
        this.repository = repository;
    }

    public Feedback saveFeedback(String message) {

        String sentiment = SentimentAnalyzer.analyze(message);

        Feedback feedback = new Feedback();
        feedback.setMessage(message);
        feedback.setSentiment(sentiment);

        return repository.save(feedback);
    }

    public List<Feedback> getAll() {
        return repository.findAll();
    }
}