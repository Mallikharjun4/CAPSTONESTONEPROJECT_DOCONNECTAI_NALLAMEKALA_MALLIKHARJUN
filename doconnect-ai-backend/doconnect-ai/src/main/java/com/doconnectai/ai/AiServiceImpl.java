package com.doconnectai.ai;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class AiServiceImpl implements AiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient =
            WebClient.builder().build();

    @Override
    public String generateAnswer(String question) {

        return callGemini(
                "Answer this question clearly:\n" + question);
    }

    @Override
    public String summarizeText(String text) {

        return callGemini(
                "Summarize the following text in a concise way:\n"
                        + text);
    }

    @Override
    public String enhanceGrammar(String text) {

        return callGemini(
                "Correct grammar and improve readability:\n"
                        + text);
    }

    private String callGemini(String prompt) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                        + apiKey;

        Map<String, Object> body = Map.of(
                "contents",
                new Object[]{
                        Map.of(
                                "parts",
                                new Object[]{
                                        Map.of("text", prompt)
                                }
                        )
                }
        );

        try {

            return webClient.post()
                    .uri(url)
                    .bodyValue(body)
                    .retrieve()
                    .bodyToMono(String.class)
                    .block();

        } catch (Exception e) {

            e.printStackTrace();

            return "AI Service temporarily unavailable.";
        }
    }
}