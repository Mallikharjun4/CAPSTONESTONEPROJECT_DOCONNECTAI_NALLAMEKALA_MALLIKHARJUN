package com.doconnectai.analytics;

import java.util.List;

public interface AnalyticsService {

    AnalyticsResponse getDashboardData();

    List<String> getTrendingTopics();

    long getActiveUsers();

    EngagementResponse getEngagementMetrics();

    SentimentResponse analyzeSentiment(
            SentimentRequest request);
}