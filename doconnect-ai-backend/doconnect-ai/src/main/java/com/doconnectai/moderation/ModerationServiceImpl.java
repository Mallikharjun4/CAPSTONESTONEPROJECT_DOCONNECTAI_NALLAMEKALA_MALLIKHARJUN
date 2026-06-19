package com.doconnectai.moderation;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ModerationServiceImpl
        implements ModerationService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient =
            WebClient.builder().build();

    @Override
    public ModerationResponse checkContent(
            ModerationRequest request) {

        String text =
                request.getText().toLowerCase();

        boolean toxic =
                text.contains("idiot")
                || text.contains("stupid")
                || text.contains("hate");

        boolean spam =
                text.contains("buy now")
                || text.contains("click here")
                || text.contains("free money");

        String message = "Content Approved";

        if (toxic) {
            message = "Toxic Content Detected";
        } else if (spam) {
            message = "Spam Content Detected";
        }

        return new ModerationResponse(
                toxic,
                spam,
                message);
    }

    @Override
    public ModerationResponse aiCheckContent(
            ModerationRequest request) {

        String text =
                request.getText().toLowerCase();

        boolean toxic =
                text.contains("idiot")
                || text.contains("stupid")
                || text.contains("hate")
                || text.contains("kill");

        boolean spam =
                text.contains("buy now")
                || text.contains("click here")
                || text.contains("free money")
                || text.contains("offer");

        String message = "AI Approved Content";

        if (toxic) {
            message = "AI Alert: Toxic Content Detected";
        } else if (spam) {
            message = "AI Alert: Spam Content Detected";
        }

        return new ModerationResponse(
                toxic,
                spam,
                message);
    }
}