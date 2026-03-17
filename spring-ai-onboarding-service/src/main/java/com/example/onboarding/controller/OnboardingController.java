package com.example.onboarding.controller;

import com.example.onboarding.model.ClientProfile;
import com.example.onboarding.model.OnboardingDocumentResponse;
import com.example.onboarding.service.OnboardingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/onboarding")
@RequiredArgsConstructor
@org.springframework.web.bind.annotation.CrossOrigin
public class OnboardingController {

    private final OnboardingService onboardingService;

    @PostMapping("/generate")
    public OnboardingDocumentResponse generate(@RequestBody ClientProfile profile) {
        return onboardingService.generateOnboardingSummary(profile);
    }
}
