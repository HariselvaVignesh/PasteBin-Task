package com.example.pastebin.service;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.pastebin.entity.Paste;
import com.example.pastebin.excpetion.PasteNotFoundException;
import com.example.pastebin.repository.PasteRepository;
import com.example.pastebin.util.TimeProvider;

import jakarta.servlet.http.HttpServletRequest;

@Service
public class PasteService {

    private final PasteRepository repository;
    private final TimeProvider timeProvider;

    public PasteService(PasteRepository repository, TimeProvider timeProvider) {
        this.repository = repository;
        this.timeProvider = timeProvider;
    }

    // CREATE PASTE
    public Paste createPaste(String content, Integer ttlSeconds, Integer maxViews) {
        Instant now = timeProvider.now();

        Paste paste = new Paste();
        paste.setId(UUID.randomUUID().toString());
        paste.setContent(content);
        paste.setCreatedAt(now);
        paste.setViewCount(0);
        paste.setMaxViews(maxViews);

        if (ttlSeconds != null) {
            paste.setExpiresAt(now.plusSeconds(ttlSeconds));
        }

        return repository.save(paste);
    }

    // FETCH PASTE (JSON or HTML)
    @Transactional
    public Paste fetchPaste(String id, HttpServletRequest request) {
        Instant now = timeProvider.now(request);

        // PESSIMISTIC LOCK to avoid race conditions
        Paste paste = repository.findByIdForUpdate(id)
                .orElseThrow(PasteNotFoundException::new);

        if (isExpired(paste, now)) {
            throw new PasteNotFoundException();
        }

        paste.setViewCount(paste.getViewCount() + 1);
        return paste;
    }

    private boolean isExpired(Paste paste, Instant now) {
        if (paste.getExpiresAt() != null && now.isAfter(paste.getExpiresAt())) {
            return true;
        }
        if (paste.getMaxViews() != null && paste.getViewCount() >= paste.getMaxViews()) {
            return true;
        }
        return false;
    }
}
