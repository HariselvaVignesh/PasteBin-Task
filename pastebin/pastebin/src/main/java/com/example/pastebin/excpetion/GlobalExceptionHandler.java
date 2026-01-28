package com.example.pastebin.excpetion;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseBody
    public ResponseEntity<Map<String, String>> handleBadRequest(IllegalArgumentException ex) {
        return ResponseEntity.badRequest()
                .body(Map.of("error", ex.getMessage()));
    }

    @ExceptionHandler(PasteNotFoundException.class)
    @ResponseBody
    public ResponseEntity<Map<String, String>> handlePasteNotFound(PasteNotFoundException ex) {
        return ResponseEntity.status(404)
                .body(Map.of("error", "Paste not found"));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    @ResponseBody
    public ResponseEntity<Map<String, String>> handleValidation(MethodArgumentNotValidException ex) {
        String message = ex.getBindingResult()
                           .getAllErrors()
                           .get(0)
                           .getDefaultMessage();

        return ResponseEntity.badRequest()
                .body(Map.of("error", message));
    }
}
