package com.microservices.ai.service;

import com.microservices.ai.model.ComplaintSummary;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatLanguageModel;
import dev.langchain4j.service.AiServices;
import org.springframework.stereotype.Service;

/**
 * Service layer that encapsulates AI logic for complaint analysis.
 */
@Service
public class ComplaintAnalysisService {
    
    private final CustomerServiceAI aiService;

    public ComplaintAnalysisService(ChatLanguageModel model) {
        this.aiService = AiServices.builder(CustomerServiceAI.class)
                .chatLanguageModel(model)
                .chatMemory(MessageWindowChatMemory.withMaxMessages(10))
                .build();
    }

    /**
     * Analyzes a customer complaint and returns sanitized, structured output.
     * 
     * @param complaintText The raw complaint text (potentially malicious)
     * @return ComplaintSummary The sanitized, validated result
     * @throws IllegalStateException if LLM output doesn't match schema
     */
    public ComplaintSummary analyzeComplaint(String complaintText) {
        try {
            return aiService.analyzeComplaint(complaintText);
        } catch (Exception e) {
            throw new IllegalStateException(
                "Sanitization Failed: LLM output did not match the expected schema.", e
            );
        }
    }
}
