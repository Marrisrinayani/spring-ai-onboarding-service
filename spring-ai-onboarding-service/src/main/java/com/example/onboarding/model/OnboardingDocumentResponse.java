package com.example.onboarding.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OnboardingDocumentResponse {
    private String summary;
    
    @com.fasterxml.jackson.annotation.JsonProperty("next_steps")
    private List<String> next_steps;
    
    @com.fasterxml.jackson.annotation.JsonProperty("risk_flags")
    private List<String> risk_flags;
}
