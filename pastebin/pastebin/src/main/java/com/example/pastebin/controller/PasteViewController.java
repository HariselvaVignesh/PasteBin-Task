package com.example.pastebin.controller;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.HtmlUtils;

import com.example.pastebin.entity.Paste;
import com.example.pastebin.service.PasteService;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/p")
public class PasteViewController {

    private final PasteService pasteService;

    public PasteViewController(PasteService pasteService) {
        this.pasteService = pasteService;
    }

    @GetMapping(value = "/{id}", produces = MediaType.TEXT_HTML_VALUE)
    public String viewPaste(@PathVariable String id, HttpServletRequest request) {
        Paste paste = pasteService.fetchPaste(id, request);

        // escape content to avoid XSS
        String safeContent = HtmlUtils.htmlEscape(paste.getContent())
                .replaceAll("\n", "<br>"); // preserve line breaks

        return "<!DOCTYPE html>" +
                "<html>" +
                "<head><title>Paste " + paste.getId() + "</title></head>" +
                "<body>" +
                "<pre>" + safeContent + "</pre>" +
                "</body>" +
                "</html>";
    }
}
