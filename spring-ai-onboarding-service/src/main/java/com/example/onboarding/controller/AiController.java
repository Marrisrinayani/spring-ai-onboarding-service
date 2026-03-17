package com.example.onboarding.controller;

import com.example.onboarding.service.AiTestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")
@RequiredArgsConstructor
@org.springframework.web.bind.annotation.CrossOrigin
public class AiController {

    private final AiTestService aiService;

    @GetMapping("/ask")
    public String ask(@RequestParam(defaultValue = "Explain KYC compliance in banking") String q) {
        return aiService.askAI(q);
    }
}
