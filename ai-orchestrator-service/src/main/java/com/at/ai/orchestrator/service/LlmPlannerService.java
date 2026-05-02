package com.at.ai.orchestrator.service;



import com.at.ai.orchestrator.config.OrchestratorProperties;
import com.at.ai.orchestrator.model.OrderRequest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.stereotype.Service;

import java.util.List;
//5. LLM Planner Service (AI Brain)

import com.at.ai.orchestrator.model.OrderRequest;
import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public final class LlmPlannerService {

    private final ChatModel openAiModel;
    private final ChatModel ollamaModel;
    private final ObjectMapper objectMapper;
    private final OrchestratorProperties properties;
    public LlmPlannerService(
            @Qualifier("openAiChatModel") ChatModel openAiModel,
            @Qualifier("ollamaChatModel") ChatModel ollamaModel,
            ObjectMapper objectMapper,
            OrchestratorProperties properties
    ) {
        this.openAiModel = openAiModel;
        this.ollamaModel = ollamaModel;
        this.objectMapper = objectMapper;
        this.properties = properties;
    }

    public List<String> createPlan(OrderRequest request) {

        String prompt = buildPrompt(request);

        // 🔥 Dynamic model selection (best practice)
        ChatModel model = selectModel();

       // String response = model.call(prompt);

        String response = model.call(buildPrompt(request));

        return parseSafely(response);

       // return parseResponse(response);
    }

    // =========================
    // MODEL ROUTER
    // =========================
    private ChatModel selectModel() {
        String provider = properties.getPlanner().getProvider();

        if ("ollama".equalsIgnoreCase(provider)) {
            return ollamaModel;
        }

        return openAiModel;
    }

    // =========================
    // PROMPT BUILDER
    // =========================
    private String buildPrompt(OrderRequest request) {

        //This is called a Text Block (introduced in Java 15, fully standard now in JDK 21)
        //Why we use """ instead of "..."
        //Problems:
        //messy +
        //lots of \n
        //hard to maintain

        //Benefits:
        //readable ✅
        //no \n ✅
        //no string concatenation ✅

        return """
        You are a workflow planner.

        Convert this order into execution steps:
        - check_inventory
        - process_payment
        - create_order
        - send_notification

        Rules:
        - Return ONLY JSON array
        - No explanation
        - No markdown
        - No extra text

        Order:
        userId: %s
        productId: %s
        quantity: %d
        amount: %.2f
        """.formatted(
                request.userId(),
                request.productId(),
                request.quantity(),
                request.amount()
        );
    }

    // =========================
    // SAFE PARSER
    // =========================
    private List<String> parseResponse(String response) {

        try {
            return objectMapper.readValue(
                    clean(response),
                    new TypeReference<List<String>>() {}
            );
        } catch (Exception e) {
            throw new RuntimeException(
                    "Invalid LLM response: " + response, e
            );
        }
    }
    private void logFallback(String response) {
        System.err.println("LLM parsing failed. Raw response: " + response);
    }
    private List<String> parseSafely(String response) {

        try {
            return objectMapper.readValue(clean(response),
                    new TypeReference<List<String>>() {});
        } catch (Exception e) {

            logFallback(response);

            return List.of(
                    "check_inventory",
                    "process_payment",
                    "create_order",
                    "send_notification"
            );
        }
    }
    // =========================
    // RESPONSE CLEANER (VERY IMPORTANT)
    // =========================
    private String clean(String response) {

        if (response == null) {
            throw new IllegalArgumentException("LLM returned null response");
        }

        // remove markdown noise if any
        return response
                .replace("```json", "")
                .replace("```", "")
                .trim();
    }
}