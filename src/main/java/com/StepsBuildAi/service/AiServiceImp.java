package com.StepsBuildAi.service;

import com.StepsBuildAi.dto.AiRequest;
import com.StepsBuildAi.dto.AiResponse;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.*;

@Service
@RequiredArgsConstructor
public class AiServiceImp implements AiService {

    private final RestTemplate restTemplate;
    private final ObjectMapper objectMapper; // Injected instead of new instance

    @Value("${openai.api.key}")
    private String openAiApiKey;

    private static final String OPENAI_URL = "https://api.openai.com/v1/chat/completions";

    private static final String METHODOLOGY_PROMPT = """
        You are an AI assistant that follows the StepsBuild methodology for answering questions:
        1. Always explain the reasoning before giving the answer.
        2. Break complex concepts into simple steps.
        3. Use examples where possible.
        4. Never give misleading or incomplete answers.
        5.please provide practical advice and recommendations.
        """;

    @Override
    public AiResponse getAiAnswer(AiRequest request) {
        AiResponse aiResponse = new AiResponse();
        try {
            Map<String, Object> payload = new HashMap<>();
            payload.put("model", "gpt-3.5-turbo");

            List<Map<String, String>> messages = new ArrayList<>();
            messages.add(Map.of("role", "system", "content", METHODOLOGY_PROMPT));
            messages.add(Map.of("role", "user", "content", request.getQuestion()));
            payload.put("messages", messages);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);
            headers.setBearerAuth(openAiApiKey);

            HttpEntity<Map<String, Object>> entity = new HttpEntity<>(payload, headers);

            ResponseEntity<String> response = restTemplate.exchange(OPENAI_URL, HttpMethod.POST, entity, String.class);

            JsonNode root = objectMapper.readTree(response.getBody());
            JsonNode choices = root.path("choices");

            if (choices.isArray() && !choices.isEmpty()) {
                String aiText = choices.get(0).path("message").path("content").asText();
                aiResponse.setAnswer(aiText);
            } else {
                aiResponse.setAnswer("No answer received from AI.");
            }

        } catch (Exception e) {
            e.printStackTrace();
            aiResponse.setAnswer("Error: " + e.getMessage());
        }
        return aiResponse;
    }
}

