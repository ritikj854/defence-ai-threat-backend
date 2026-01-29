package com.defence.threatdetection.service;

import com.defence.threatdetection.ai.AiClient;
import com.defence.threatdetection.dto.ThreatResponse;
import com.defence.threatdetection.entity.ThreatReport;
import com.defence.threatdetection.repository.ThreatRepository;
import org.json.JSONObject;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ThreatService {

    private final AiClient aiClient;
    private final ThreatRepository repo;

    public ThreatService(AiClient aiClient, ThreatRepository repo) {
        this.aiClient = aiClient;
        this.repo = repo;
    }

    public ThreatResponse analyzeThreat(String message) {

        // Call dummy AI (returns JSON string)
        String aiResult = aiClient.analyzeThreat(message);

        // Convert returned string into JSON object
        JSONObject obj = new JSONObject(aiResult);

        // Prepare entity
        ThreatReport report = new ThreatReport();
        report.setInputText(message);
        report.setThreatType(obj.getString("threatType"));
        report.setSeverityScore(obj.getInt("severityScore"));
        report.setRecommendedAction(obj.getString("recommendedAction"));
        report.setReportTime(LocalDateTime.now());

        // Save to MongoDB
        repo.save(report);

        // Prepare response
        ThreatResponse response = new ThreatResponse();
        response.setId(report.getId()); // <-- Add this line
        response.setThreatType(report.getThreatType());
        response.setSeverityScore(report.getSeverityScore());
        response.setRecommendedAction(report.getRecommendedAction());
        response.setTimestamp(report.getReportTime());

        return response;
    }
    public List<ThreatReport> getAllReports() {
         return repo.findAll();
    }

    public ThreatReport getReportById(String id) {
        return repo.findById(id).orElse(null);
    }


}