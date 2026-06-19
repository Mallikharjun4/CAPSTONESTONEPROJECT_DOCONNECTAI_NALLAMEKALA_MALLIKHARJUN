package com.doconnectai.service;

import java.util.List;

import com.doconnectai.dto.request.AnswerRequest;
import com.doconnectai.dto.response.AnswerResponse;

public interface AnswerService {

    AnswerResponse createAnswer(
            AnswerRequest request);

    List<AnswerResponse> getAnswersByQuestion(
            Long questionId);
}