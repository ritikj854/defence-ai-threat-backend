package com.defence.threatdetection.ai;

import org.springframework.stereotype.Component;

@Component
public class AiClient {

    // Dummy method for testing backend
    public String analyzeThreat(String text) {
        return "{\"threatType\":\"Drone\",\"severityScore\":80,\"recommendedAction\":\"Alert security\"}";
    }
}