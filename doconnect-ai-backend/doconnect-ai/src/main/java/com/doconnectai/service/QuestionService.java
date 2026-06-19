package com.doconnectai.service;

import java.util.List;

import com.doconnectai.dto.request.QuestionRequest;
import com.doconnectai.dto.response.QuestionResponse;

public interface QuestionService {

    QuestionResponse createQuestion(
            QuestionRequest request);

    List<QuestionResponse> getAllQuestions();

    QuestionResponse getQuestionById(
            Long id);

    List<QuestionResponse> getSimilarQuestions(
            Long questionId);

    List<QuestionResponse> searchQuestions(
            String keyword);
}