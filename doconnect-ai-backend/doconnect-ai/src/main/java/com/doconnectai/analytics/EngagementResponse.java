package com.doconnectai.analytics;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EngagementResponse {

    private long questions;
    private long answers;
    private double engagementScore;
}