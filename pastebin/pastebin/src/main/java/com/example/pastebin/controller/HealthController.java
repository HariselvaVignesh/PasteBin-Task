package com.example.pastebin.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pastebin.repository.PasteRepository;

@RestController
public class HealthController {

    private final PasteRepository pasteRepository;

    public HealthController(PasteRepository pasteRepository) {
        this.pasteRepository = pasteRepository;
    }

    @GetMapping("/api/healthz")
    public Map<String, Boolean> health() {
        try {
            pasteRepository.count(); // This will throw if DB is down
            return Map.of("ok", true);
        } catch (Exception e) {
            return Map.of("ok", false);
        }
    }
}
