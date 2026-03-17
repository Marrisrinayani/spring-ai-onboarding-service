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
public class ClientProfile {
    private String clientName;
    private String industry;
    private List<String> services;
    private String region;
    private String tier;
}
