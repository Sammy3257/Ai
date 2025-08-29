package com.StepsBuildAi.service;

import com.StepsBuildAi.dto.AiRequest;
import com.StepsBuildAi.dto.AiResponse;

public interface AiService {
    AiResponse getAiAnswer(AiRequest request);
}
