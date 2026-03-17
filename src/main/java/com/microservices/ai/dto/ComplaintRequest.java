package com.microservices.ai.dto;

import jakarta.validation.constraints.NotBlank;

/**
 * Request DTO for complaint analysis.
 */
public record ComplaintRequest(
        @NotBlank(message = "Complaint text is required")
        String text
) {}
