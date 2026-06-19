package com.doconnectai.analytics;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AnalyticsResponse {

    private long totalUsers;
    private long totalQuestions;
    private long totalAnswers;
    private long activeUsers;
}