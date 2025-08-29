package com.StepsBuildAi.controller;

import com.StepsBuildAi.dto.AiRequest;
import com.StepsBuildAi.dto.AiResponse;
import com.StepsBuildAi.service.AiService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
public class AiController {

    private final AiService aiService;

    @PostMapping("/query")
    public AiResponse askAI(@RequestBody AiRequest request) {
        return aiService.getAiAnswer(request);
    }
}
