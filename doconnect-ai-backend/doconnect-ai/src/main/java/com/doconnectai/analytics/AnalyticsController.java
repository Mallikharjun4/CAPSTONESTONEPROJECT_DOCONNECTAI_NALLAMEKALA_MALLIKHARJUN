package com.doconnectai.analytics;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/analytics")
@CrossOrigin("*")
public class AnalyticsController {

    private final AnalyticsService analyticsService;

    public AnalyticsController(
            AnalyticsService analyticsService) {

        this.analyticsService = analyticsService;
    }

    @GetMapping("/dashboard")
    public ResponseEntity<AnalyticsResponse>
    getDashboard() {

        return ResponseEntity.ok(
                analyticsService.getDashboardData());
    }

    @GetMapping("/trending-topics")
    public ResponseEntity<List<String>>
    getTrendingTopics() {

        return ResponseEntity.ok(
                analyticsService.getTrendingTopics());
    }

    @GetMapping("/active-users")
    public ResponseEntity<Long>
    getActiveUsers() {

        return ResponseEntity.ok(
                analyticsService.getActiveUsers());
    }

    @GetMapping("/engagement")
    public ResponseEntity<EngagementResponse>
    getEngagementMetrics() {

        return ResponseEntity.ok(
                analyticsService.getEngagementMetrics());
    }

    @PostMapping("/sentiment")
    public ResponseEntity<SentimentResponse>
    analyzeSentiment(
            @RequestBody SentimentRequest request) {

        return ResponseEntity.ok(
                analyticsService.analyzeSentiment(
                        request));
    }
}