package com.teamzemo.bfhl_surendra.controller;

import com.teamzemo.bfhl_surendra.config.BfhlProperties;
import com.teamzemo.bfhl_surendra.dto.BfhlResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.List;
import java.util.Locale;

@RestControllerAdvice
public class BfhlExceptionHandler {

    private final BfhlProperties properties;

    public BfhlExceptionHandler(BfhlProperties properties) {
        this.properties = properties;
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<BfhlResponse> handle(Exception exception) {
        BfhlResponse response = new BfhlResponse(
                false,
                userId(),
                properties.email(),
                properties.rollNumber(),
                List.of(),
                List.of(),
                List.of(),
                List.of(),
                "0",
                ""
        );
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    private String userId() {
        return properties.fullName()
                .trim()
                .toLowerCase(Locale.ROOT)
                .replaceAll("\\s+", "_")
                + "_"
                + properties.dateOfBirth();
    }
}
