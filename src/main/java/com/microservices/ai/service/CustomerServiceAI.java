package com.microservices.ai.service;

import com.microservices.ai.model.ComplaintSummary;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;

/**
 * Declarative AI Service Interface.
 * LangChain4j handles the complex prompting required to force the LLM into JSON mode.
 */
public interface CustomerServiceAI {
    @SystemMessage("You analyze customer complaints. You must strictly return JSON matching the schema.")
    @UserMessage("Analyze this customer complaint: {{complaintText}}") // could also use {{it}} for single-argument
    ComplaintSummary analyzeComplaint(String complaintText);
}
