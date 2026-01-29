package com.defence.threatdetection.controller;

import com.defence.threatdetection.dto.ThreatRequest;
import com.defence.threatdetection.dto.ThreatResponse;
import com.defence.threatdetection.entity.ThreatReport;
import com.defence.threatdetection.service.ThreatService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/threat")
@CrossOrigin(origins = "http://localhost:3000") // ✅ allow React frontend
public class ThreatController {

    private final ThreatService service;

    public ThreatController(ThreatService service) {
        this.service = service;
    }

    // ✅ 1. Analyze threat (POST)
    @PostMapping("/analyze")
    public ThreatResponse analyze(@RequestBody ThreatRequest request) {
        return service.analyzeThreat(request.getMessage());
    }

    // ✅ 2. Get all stored reports (GET)
    @GetMapping("/all")
    public List<ThreatReport> getAllReports() {
        return service.getAllReports();
    }

    @GetMapping("/report/{id}")
    public ThreatReport getReportById(@PathVariable String id) {
        return service.getReportById(id);
    }
}