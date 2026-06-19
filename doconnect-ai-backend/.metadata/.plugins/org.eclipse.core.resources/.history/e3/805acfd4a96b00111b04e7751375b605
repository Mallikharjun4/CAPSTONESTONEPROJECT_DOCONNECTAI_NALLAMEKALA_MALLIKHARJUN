package com.doconnectai.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.doconnectai.dto.request.QuestionRequest;
import com.doconnectai.dto.response.QuestionResponse;
import com.doconnectai.service.QuestionService;

@RestController
@RequestMapping("/api/questions")
@CrossOrigin("*")
public class QuestionController {


private static final Logger logger =
        LoggerFactory.getLogger(QuestionController.class);

private final QuestionService questionService;

public QuestionController(
        QuestionService questionService) {

    this.questionService = questionService;
}

@PostMapping
public ResponseEntity<QuestionResponse>
createQuestion(
        @RequestBody QuestionRequest request) {

    logger.info(
            "Creating question: {}",
            request.getTitle());

    QuestionResponse response =
            questionService.createQuestion(
                    request);

    logger.info(
            "Question created successfully: {}",
            response.getId());

    return ResponseEntity.ok(response);
}

@GetMapping
public ResponseEntity<List<QuestionResponse>>
getAllQuestions() {

    logger.info(
            "Fetching all questions");

    return ResponseEntity.ok(
            questionService.getAllQuestions());
}

@GetMapping("/search")
public ResponseEntity<List<QuestionResponse>>
searchQuestions(
        @RequestParam String keyword) {

    logger.info(
            "Searching questions with keyword: {}",
            keyword);

    return ResponseEntity.ok(
            questionService.searchQuestions(
                    keyword));
}

@GetMapping("/{id}")
public ResponseEntity<QuestionResponse>
getQuestionById(
        @PathVariable Long id) {

    logger.info(
            "Fetching question with id: {}",
            id);

    return ResponseEntity.ok(
            questionService.getQuestionById(id));
}

@GetMapping("/recommend/{id}")
public ResponseEntity<List<QuestionResponse>>
getSimilarQuestions(
        @PathVariable Long id) {

    logger.info(
            "Fetching similar questions for question id: {}",
            id);

    return ResponseEntity.ok(
            questionService.getSimilarQuestions(id));
}


}
