package com.doconnectai.dto.response;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class AnswerResponse {

    private Long id;
    private String content;
    private LocalDateTime createdAt;
}