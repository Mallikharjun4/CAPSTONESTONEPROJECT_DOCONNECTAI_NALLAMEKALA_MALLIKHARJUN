package com.doconnectai.ai;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.doconnectai.dto.request.AiRequest;
import com.doconnectai.dto.response.AiResponse;

@RestController
@RequestMapping("/api/ai")
@CrossOrigin("*")
public class AiController {

    private final AiService aiService;

    public AiController(AiService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/generate-answer")
    public ResponseEntity<AiResponse> generateAnswer(
            @RequestBody AiRequest request) {

        return ResponseEntity.ok(
                new AiResponse(
                        aiService.generateAnswer(
                                request.getQuestion())));
    }

    @PostMapping("/summarize")
    public ResponseEntity<AiResponse> summarize(
            @RequestBody AiRequest request) {

        return ResponseEntity.ok(
                new AiResponse(
                        aiService.summarizeText(
                                request.getText())));
    }

    @PostMapping("/grammar")
    public ResponseEntity<AiResponse> grammarEnhancement(
            @RequestBody AiRequest request) {

        return ResponseEntity.ok(
                new AiResponse(
                        aiService.enhanceGrammar(
                                request.getText())));
    }
}