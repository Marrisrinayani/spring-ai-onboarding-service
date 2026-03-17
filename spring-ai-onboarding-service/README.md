# Spring AI Onboarding Service

This project implements an AI-powered client onboarding system using Spring AI and Google Gemini.

## Features
- Basic AI query endpoint
- Structured client onboarding generation
- Automatic JSON parsing using Jackson
- Retry logic for malformed AI responses
- Token usage and performance logging

## Prerequisites
- Java 17+
- Maven
- Google AI (Gemini) API Key

## Configuration
The following properties are configured in `application.properties`:
- `spring.ai.google.ai.gemini.api-key`: (Already set with your provided key)
- `spring.ai.google.ai.gemini.chat.options.model`: gemini-1.5-flash

## API Endpoints

### 1. Simple AI Ask
**GET** `/api/ai/ask?q=Explain KYC compliance in banking`

### 2. Generate Onboarding Document
**POST** `/api/onboarding/generate`

**Sample Request Body:**
```json
{
  "clientName": "TechGlobal Inc",
  "industry": "Software Development",
  "services": ["Cloud Infrastructure", "Cybersecurity"],
  "region": "Europe",
  "tier": "Enterprise"
}
```

**Sample Response Body:**
```json
{
 "summary": "TechGlobal Inc is an Enterprise-tier client based in Europe, specializing in Software Development with a focus on Cloud Infrastructure and Cybersecurity. This profile indicates a need for robust, scalable financial services and high-level security compliance.",
 "next_steps": [
  "Review European regional compliance requirements",
  "Initialize cybersecurity risk assessment",
  "Prepare enterprise-level service agreement"
 ],
 "risk_flags": [
  "Cross-border data privacy regulations (GDPR)",
  "High-tier service level expectations"
 ]
}
```

## Logging
The application logs the following:
- Prompt generation status
- Raw AI response (DEBUG level)
- Response time
- Token usage (Prompt, Completion, Total)
