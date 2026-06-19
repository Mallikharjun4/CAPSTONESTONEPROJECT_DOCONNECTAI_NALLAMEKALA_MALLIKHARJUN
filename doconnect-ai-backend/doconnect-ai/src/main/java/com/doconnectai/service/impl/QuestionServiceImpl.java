package com.doconnectai.service.impl;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.stereotype.Service;

import com.doconnectai.dto.request.QuestionRequest;
import com.doconnectai.dto.response.QuestionResponse;
import com.doconnectai.entity.Question;
import com.doconnectai.recommendation.RecommendationService;
import com.doconnectai.repository.QuestionRepository;
import com.doconnectai.service.QuestionService;

@Service
public class QuestionServiceImpl implements QuestionService {

    private final QuestionRepository questionRepository;
    private final RecommendationService recommendationService;

    public QuestionServiceImpl(
            QuestionRepository questionRepository,
            RecommendationService recommendationService) {

        this.questionRepository = questionRepository;
        this.recommendationService = recommendationService;
    }

    @Override
    public QuestionResponse createQuestion(
            QuestionRequest request) {

        Question question = Question.builder()
                .title(request.getTitle())
                .description(request.getDescription())
                .tags(
                        recommendationService.predictTags(
                                request.getTitle(),
                                request.getDescription()))
                .createdAt(LocalDateTime.now())
                .build();

        question = questionRepository.save(question);

        return mapToResponse(question);
    }

    @Override
    public List<QuestionResponse> getAllQuestions() {

        return questionRepository.findAll()
                .stream()
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public QuestionResponse getQuestionById(
            Long id) {

        Question question = questionRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Question not found"));

        return mapToResponse(question);
    }

    @Override
    public List<QuestionResponse> getSimilarQuestions(
            Long questionId) {

        Question question = questionRepository
                .findById(questionId)
                .orElseThrow(() ->
                        new RuntimeException("Question not found"));

        String[] tags = question.getTags().split(",");

        String firstTag = tags[0];

        return questionRepository
                .findByTagsContaining(firstTag)
                .stream()
                .filter(q -> !q.getId().equals(questionId))
                .map(this::mapToResponse)
                .toList();
    }

    @Override
    public List<QuestionResponse> searchQuestions(
            String keyword) {

        List<Question> questions =
                questionRepository
                        .findByTitleContainingIgnoreCase(
                                keyword);

        if (questions.isEmpty()) {

            questions =
                    questionRepository
                            .findByDescriptionContainingIgnoreCase(
                                    keyword);
        }

        return questions.stream()
                .map(this::mapToResponse)
                .toList();
    }

    private QuestionResponse mapToResponse(
            Question question) {

        return QuestionResponse.builder()
                .id(question.getId())
                .title(question.getTitle())
                .description(question.getDescription())
                .tags(question.getTags())
                .createdAt(question.getCreatedAt())
                .build();
    }
}