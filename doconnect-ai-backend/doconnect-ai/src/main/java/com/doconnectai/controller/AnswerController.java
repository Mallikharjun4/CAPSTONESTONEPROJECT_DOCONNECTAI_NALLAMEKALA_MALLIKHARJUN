package com.doconnectai.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.doconnectai.dto.request.AnswerRequest;
import com.doconnectai.dto.response.AnswerResponse;
import com.doconnectai.service.AnswerService;

@RestController
@RequestMapping("/api/answers")
@CrossOrigin("*")
public class AnswerController {


private static final Logger logger =
        LoggerFactory.getLogger(AnswerController.class);

private final AnswerService answerService;

public AnswerController(
        AnswerService answerService) {

    this.answerService = answerService;
}

@PostMapping
public ResponseEntity<AnswerResponse>
createAnswer(
        @RequestBody AnswerRequest request) {

    logger.info(
            "Posting answer for question id: {}",
            request.getQuestionId());

    AnswerResponse response =
            answerService.createAnswer(request);

    logger.info(
            "Answer created successfully");

    return ResponseEntity.ok(response);
}

@GetMapping("/{questionId}")
public ResponseEntity<List<AnswerResponse>>
getAnswers(
        @PathVariable Long questionId) {

    logger.info(
            "Fetching answers for question id: {}",
            questionId);

    return ResponseEntity.ok(
            answerService.getAnswersByQuestion(
                    questionId));
}


}
