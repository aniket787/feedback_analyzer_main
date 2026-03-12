package com.feedback.model;

import jakarta.persistence.*;

@Entity
public class Feedback {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String message;

    private String sentiment;

    public Long getId() {
        return id;
    }

    public String getMessage() {
        return message;
    }

    public String getSentiment() {
        return sentiment;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setSentiment(String sentiment) {
        this.sentiment = sentiment;
    }
}