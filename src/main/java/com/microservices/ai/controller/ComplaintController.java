package com.microservices.ai.controller;

import com.microservices.ai.dto.ApiResponse;
import com.microservices.ai.dto.ComplaintRequest;
import com.microservices.ai.model.ComplaintSummary;
import com.microservices.ai.service.ComplaintAnalysisService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * REST Controller for AI-powered complaint analysis.
 * <p>
 * This controller demonstrates secure AI integration in a microservice:
 * - Accepts untrusted user input
 * - Returns sanitized, structured output via strict schemas
 * - Prevents prompt injection attacks
 * - Provides type-safe API responses
 */
@RestController
@RequestMapping("/api/complaints")
public class ComplaintController {
    
    private final ComplaintAnalysisService analysisService;

    public ComplaintController(ComplaintAnalysisService analysisService) {
        this.analysisService = analysisService;
    }

    /**
     * Analyzes a customer complaint using AI.
     * <p>
     * POST /api/complaints/analyze
     */
    @PostMapping("/analyze")
    public ResponseEntity<ApiResponse<ComplaintSummary>> analyzeComplaint(
            @Valid @RequestBody ComplaintRequest request) {
        try {
            ComplaintSummary result = analysisService.analyzeComplaint(request.text());

            return ResponseEntity.ok(ApiResponse.success(result));
        } catch (IllegalStateException e) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to analyze complaint: " + e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Internal server error: " + e.getMessage()));
        }
    }
}
