package com.doconnectai.dto.request;

import lombok.Data;

@Data
public class QuestionRequest {

    private String title;
    private String description;
    private String tags;
}