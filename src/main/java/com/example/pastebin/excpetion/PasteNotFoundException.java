package com.example.pastebin.excpetion;

public class PasteNotFoundException extends RuntimeException {

    public PasteNotFoundException() {
        super("Paste not found");
    }
}
