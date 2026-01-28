package com.example.pastebin.controller;

import java.net.URI;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.pastebin.dto.CreatePasteRequest;
import com.example.pastebin.dto.PasteResponse;
import com.example.pastebin.entity.Paste;
import com.example.pastebin.service.PasteService;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/pastes")
public class PasteApiController {

    private final PasteService pasteService;

    public PasteApiController(PasteService pasteService) {
        this.pasteService = pasteService;
    }

    // CREATE PASTE
    @PostMapping
    public ResponseEntity<?> createPaste(
            @Valid @RequestBody CreatePasteRequest request,
            HttpServletRequest httpRequest
    ) {
        Paste paste = pasteService.createPaste(
                request.getContent(),
                request.getTtlSeconds(),
                request.getMaxViews()
        );

        String baseUrl = httpRequest.getScheme() + "://" + httpRequest.getHeader("Host");
        String url = baseUrl + "/p/" + paste.getId();

        return ResponseEntity.created(URI.create(url))
                .body(Map.of(
                        "id", paste.getId(),
                        "url", url
                ));
    }

    // FETCH PASTE (JSON)
    @GetMapping("/{id}")
    public ResponseEntity<PasteResponse> getPaste(
            @PathVariable String id,
            HttpServletRequest request
    ) {
        Paste paste = pasteService.fetchPaste(id, request);

        Integer remainingViews = paste.getMaxViews() != null
                ? paste.getMaxViews() - paste.getViewCount()
                : null;

        return ResponseEntity.ok(new PasteResponse(
                paste.getContent(),
                remainingViews,
                paste.getExpiresAt()
        ));
    }
}
