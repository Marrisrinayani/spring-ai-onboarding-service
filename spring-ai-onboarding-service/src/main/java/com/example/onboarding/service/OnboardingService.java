package com.example.onboarding.service;

import com.example.onboarding.model.ClientProfile;
import com.example.onboarding.model.OnboardingDocumentResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class OnboardingService {

    private final ChatClient chatClient;

    public OnboardingService(ChatClient.Builder chatClientBuilder) {
        this.chatClient = chatClientBuilder.build();
    }

    public OnboardingDocumentResponse generateOnboardingSummary(ClientProfile profile) {
        log.info("Generating onboarding summary for client: {}", profile.getClientName());

        try {
            return chatClient.prompt()
                    .user(u -> u.text("""
                            Generate a professional banking onboarding summary for the following client:
                            Client Name: {client_name}
                            Industry: {industry}
                            Services: {services}
                            Region: {region}
                            Tier: {tier}
                            """)
                            .param("client_name", profile.getClientName())
                            .param("industry", profile.getIndustry())
                            .param("services", String.join(", ", profile.getServices()))
                            .param("region", profile.getRegion())
                            .param("tier", profile.getTier()))
                    .call()
                    .entity(OnboardingDocumentResponse.class);
        } catch (Exception e) {
            log.error("Error during AI onboarding generation: {}", e.getMessage(), e);
            throw new RuntimeException("Failed to generate onboarding summary: " + e.getMessage());
        }
    }
}
