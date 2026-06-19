package com.doconnectai.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class QuestionResponse {

    private Long id;
    private String title;
    private String description;
    private String tags;
    private LocalDateTime createdAt;
}