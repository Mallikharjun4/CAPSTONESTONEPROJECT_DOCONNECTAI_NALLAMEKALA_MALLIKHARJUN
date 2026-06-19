package com.doconnectai.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.doconnectai.dto.request.QuestionRequest;
import com.doconnectai.dto.response.QuestionResponse;
import com.doconnectai.entity.Question;
import com.doconnectai.recommendation.RecommendationService;
import com.doconnectai.repository.QuestionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
public class QuestionServiceImplTest {

    @Mock
    private QuestionRepository questionRepository;

    @Mock
    private RecommendationService recommendationService;

    @InjectMocks
    private QuestionServiceImpl questionService;

    @Test
    void createQuestionSuccess() {

        QuestionRequest request = new QuestionRequest();
        request.setTitle("JWT");
        request.setDescription("Explain JWT");

        when(recommendationService.predictTags(
                anyString(),
                anyString()))
                .thenReturn("jwt,spring");

        when(questionRepository.save(any(Question.class)))
                .thenAnswer(invocation ->
                        invocation.getArgument(0));

        QuestionResponse response =
                questionService.createQuestion(request);

        assertNotNull(response);
        assertEquals("JWT",
                response.getTitle());
    }

    @Test
    void getQuestionByIdSuccess() {

        Question question = Question.builder()
                .id(1L)
                .title("JWT")
                .description("Explain JWT")
                .tags("jwt,spring")
                .build();

        when(questionRepository.findById(1L))
                .thenReturn(Optional.of(question));

        QuestionResponse response =
                questionService.getQuestionById(1L);

        assertNotNull(response);
        assertEquals("JWT",
                response.getTitle());
    }

    @Test
    void getQuestionByIdNotFound() {

        when(questionRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> questionService.getQuestionById(1L));
    }

    @Test
    void getAllQuestions() {

        Question question = Question.builder()
                .id(1L)
                .title("Spring Boot")
                .build();

        when(questionRepository.findAll())
                .thenReturn(List.of(question));

        List<QuestionResponse> responses =
                questionService.getAllQuestions();

        assertEquals(1,
                responses.size());
    }

    @Test
    void searchQuestionsByTitle() {

        Question question = Question.builder()
                .id(1L)
                .title("Spring Boot")
                .build();

        when(questionRepository
                .findByTitleContainingIgnoreCase("spring"))
                .thenReturn(List.of(question));

        List<QuestionResponse> responses =
                questionService.searchQuestions("spring");

        assertEquals(1,
                responses.size());
    }

    @Test
    void searchQuestionsByDescription() {

        Question question = Question.builder()
                .id(1L)
                .description("JWT Authentication")
                .build();

        when(questionRepository
                .findByTitleContainingIgnoreCase("jwt"))
                .thenReturn(List.of());

        when(questionRepository
                .findByDescriptionContainingIgnoreCase("jwt"))
                .thenReturn(List.of(question));

        List<QuestionResponse> responses =
                questionService.searchQuestions("jwt");

        assertEquals(1,
                responses.size());
    }
}