package com.example.pastebin.util;

import java.time.Instant;

import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;

@Component
public class TimeProvider {

    public Instant now() {
        return Instant.now(); // For createPaste (no request context)
    }

    public Instant now(HttpServletRequest request) {
        if ("1".equals(System.getenv("TEST_MODE"))) {
            if (request != null) {
                String header = request.getHeader("x-test-now-ms");
                if (header != null) {
                    return Instant.ofEpochMilli(Long.parseLong(header));
                }
            }
        }
        return Instant.now();
    }
}