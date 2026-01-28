package com.example.pastebin.dto;

import java.time.Instant;

public class PasteResponse {

    private String content;
    private Integer remainingViews; // null if unlimited
    private Instant expiresAt;      // null if unlimited

    // Constructor
    public PasteResponse(String content, Integer remainingViews, Instant expiresAt) {
        this.content = content;
        this.remainingViews = remainingViews;
        this.expiresAt = expiresAt;
    }

    // Getters
    public String getContent() { return content; }
    public Integer getRemainingViews() { return remainingViews; }
    public Instant getExpiresAt() { return expiresAt; }
}
