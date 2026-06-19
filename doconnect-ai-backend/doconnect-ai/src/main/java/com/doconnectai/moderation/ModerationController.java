package com.doconnectai.moderation;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/moderation")
@CrossOrigin("*")
public class ModerationController {

    private final ModerationService moderationService;

    public ModerationController(
            ModerationService moderationService) {

        this.moderationService = moderationService;
    }

    @PostMapping("/check")
    public ResponseEntity<ModerationResponse>
    checkContent(
            @RequestBody ModerationRequest request) {

        return ResponseEntity.ok(
                moderationService.checkContent(
                        request));
    }

    @PostMapping("/ai-check")
    public ResponseEntity<ModerationResponse>
    aiCheckContent(
            @RequestBody ModerationRequest request) {

        return ResponseEntity.ok(
                moderationService.aiCheckContent(
                        request));
    }
}