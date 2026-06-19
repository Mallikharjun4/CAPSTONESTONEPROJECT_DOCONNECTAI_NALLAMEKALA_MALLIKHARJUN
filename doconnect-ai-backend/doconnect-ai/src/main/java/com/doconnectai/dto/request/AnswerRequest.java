package com.doconnectai.dto.request;

import lombok.Data;

@Data
public class AnswerRequest {

    private Long questionId;
    private String content;
}