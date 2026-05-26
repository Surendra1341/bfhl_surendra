package com.teamzemo.bfhl_surendra.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "bfhl")
public record BfhlProperties(
        String fullName,
        String dateOfBirth,
        String email,
        String rollNumber
) {
}
