package com.doconnectai.service.impl;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import com.doconnectai.dto.request.AnswerRequest;
import com.doconnectai.dto.response.AnswerResponse;
import com.doconnectai.entity.Answer;
import com.doconnectai.entity.Question;
import com.doconnectai.repository.AnswerRepository;
import com.doconnectai.repository.QuestionRepository;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class AnswerServiceImplTest {

    @Mock
    AnswerRepository answerRepository;

    @Mock
    QuestionRepository questionRepository;

    @InjectMocks
    AnswerServiceImpl answerService;

    @Test
    void createAnswerSuccess() {

        Question question =
                Question.builder()
                        .id(1L)
                        .build();

        AnswerRequest request =
                new AnswerRequest();

        request.setQuestionId(1L);
        request.setContent("Test Answer");

        when(questionRepository.findById(1L))
                .thenReturn(Optional.of(question));

        when(answerRepository.save(any()))
                .thenAnswer(i -> i.getArgument(0));

        AnswerResponse response =
                answerService.createAnswer(request);

        assertEquals(
                "Test Answer",
                response.getContent());
    }

    @Test
    void createAnswerQuestionNotFound() {

        AnswerRequest request =
                new AnswerRequest();

        request.setQuestionId(1L);

        when(questionRepository.findById(1L))
                .thenReturn(Optional.empty());

        assertThrows(
                RuntimeException.class,
                () -> answerService.createAnswer(request));
    }

    @Test
    void getAnswersByQuestion() {

        Answer answer = Answer.builder()
                .id(1L)
                .content("Answer")
                .build();

        when(answerRepository.findByQuestionId(1L))
                .thenReturn(List.of(answer));

        List<AnswerResponse> responses =
                answerService.getAnswersByQuestion(1L);

        assertEquals(1,
                responses.size());
    }
}