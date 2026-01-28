package com.example.pastebin.dto;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CreatePasteRequest {

    @NotBlank(message = "Content must not be empty")
    private String content;

    @Min(value = 1, message = "TTL must be >= 1")
    @JsonProperty("ttl_seconds")
    private Integer ttlSeconds;  // optional

    @Min(value = 1, message = "Max views must be >= 1")
    @JsonProperty("max_views")
    private Integer maxViews;    // optional

    // Getters & Setters
    public String getContent() { 
        return content; 
    }

    public void setContent(String content) { 
        this.content = content; 
    }

    public Integer getTtlSeconds() { 
        return ttlSeconds; 
    }

    public void setTtlSeconds(Integer ttlSeconds) { 
        this.ttlSeconds = ttlSeconds; 
    }

    public Integer getMaxViews() { 
        return maxViews; 
    }

    public void setMaxViews(Integer maxViews) { 
        this.maxViews = maxViews; 
    }
}
