package com.doconnectai.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.doconnectai.dto.request.AnswerRequest;
import com.doconnectai.dto.response.AnswerResponse;
import com.doconnectai.entity.Answer;
import com.doconnectai.entity.Question;
import com.doconnectai.repository.AnswerRepository;
import com.doconnectai.repository.QuestionRepository;
import com.doconnectai.service.AnswerService;

@Service
public class AnswerServiceImpl
        implements AnswerService {

    private final AnswerRepository answerRepository;
    private final QuestionRepository questionRepository;

    public AnswerServiceImpl(
            AnswerRepository answerRepository,
            QuestionRepository questionRepository) {

        this.answerRepository = answerRepository;
        this.questionRepository = questionRepository;
    }

    @Override
    public AnswerResponse createAnswer(
            AnswerRequest request) {

        Question question =
                questionRepository.findById(
                        request.getQuestionId())
                        .orElseThrow(() ->
                                new RuntimeException(
                                        "Question not found"));

        Answer answer = Answer.builder()
                .content(request.getContent())
                .createdAt(LocalDateTime.now())
                .question(question)
                .build();

        answer = answerRepository.save(answer);

        return map(answer);
    }

    @Override
    public List<AnswerResponse> getAnswersByQuestion(
            Long questionId) {

        return answerRepository
                .findByQuestionId(questionId)
                .stream()
                .map(this::map)
                .toList();
    }

    private AnswerResponse map(
            Answer answer) {

        return AnswerResponse.builder()
                .id(answer.getId())
                .content(answer.getContent())
                .createdAt(answer.getCreatedAt())
                .build();
    }
}