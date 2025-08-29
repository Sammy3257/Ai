package com.StepsBuildAi.dto;

import lombok.Data;

import java.util.UUID;

@Data
public class AiRequest {
    private UUID id;
    private String question;

}
