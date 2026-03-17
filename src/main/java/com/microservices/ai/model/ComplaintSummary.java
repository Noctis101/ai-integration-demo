package com.microservices.ai.model;

/**
 * Strict schema for AI output sanitization.
 * <p>
 * This record acts as a security boundary. The LLM must return JSON
 * matching this exact structure, or the call fails safely.
 */
public record ComplaintSummary(
        String category,
        String summary,
        boolean requiresHumanEscalation
) {}
