package com.defence.threatdetection.dto;

import java.time.LocalDateTime;

public class ThreatResponse {

    private String id;  // <-- NEW: MongoDB ID
    private String threatType;
    private int severityScore;
    private String recommendedAction;
    private LocalDateTime timestamp;

    // Getter and Setter for ID
    public String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }

    public String getThreatType() {
        return threatType;
    }
    public void setThreatType(String threatType) {
        this.threatType = threatType;
    }

    public int getSeverityScore() {
        return severityScore;
    }
    public void setSeverityScore(int severityScore) {
        this.severityScore = severityScore;
    }

    public String getRecommendedAction() {
        return recommendedAction;
    }
    public void setRecommendedAction(String recommendedAction) {
        this.recommendedAction = recommendedAction;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
}