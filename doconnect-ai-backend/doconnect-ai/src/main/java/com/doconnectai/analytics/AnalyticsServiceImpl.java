package com.doconnectai.analytics;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.doconnectai.entity.Question;
import com.doconnectai.repository.AnswerRepository;
import com.doconnectai.repository.QuestionRepository;
import com.doconnectai.repository.UserRepository;

@Service
public class AnalyticsServiceImpl
        implements AnalyticsService {

    private final UserRepository userRepository;
    private final QuestionRepository questionRepository;
    private final AnswerRepository answerRepository;

    @Value("${gemini.api.key}")
    private String apiKey;

    private final WebClient webClient =
            WebClient.builder().build();

    public AnalyticsServiceImpl(
            UserRepository userRepository,
            QuestionRepository questionRepository,
            AnswerRepository answerRepository) {

        this.userRepository = userRepository;
        this.questionRepository = questionRepository;
        this.answerRepository = answerRepository;
    }

    @Override
    public AnalyticsResponse getDashboardData() {

        long totalUsers =
                userRepository.count();

        long totalQuestions =
                questionRepository.count();

        long totalAnswers =
                answerRepository.count();

        long activeUsers =
                userRepository.count();

        return new AnalyticsResponse(
                totalUsers,
                totalQuestions,
                totalAnswers,
                activeUsers);
    }

    @Override
    public List<String> getTrendingTopics() {

        List<Question> questions =
                questionRepository.findAll();

        Map<String, Long> tagCount =
                questions.stream()
                        .filter(q ->
                                q.getTags() != null
                                && !q.getTags().isBlank())
                        .flatMap(q ->
                                Arrays.stream(
                                        q.getTags().split(",")))
                        .map(String::trim)
                        .collect(
                                Collectors.groupingBy(
                                        tag -> tag,
                                        Collectors.counting()));

        return tagCount.entrySet()
                .stream()
                .sorted((a, b) ->
                        Long.compare(
                                b.getValue(),
                                a.getValue()))
                .limit(5)
                .map(Map.Entry::getKey)
                .toList();
    }

    @Override
    public long getActiveUsers() {

        return userRepository.count();
    }

    @Override
    public EngagementResponse
    getEngagementMetrics() {

        long questions =
                questionRepository.count();

        long answers =
                answerRepository.count();

        double engagementScore = 0;

        if (questions > 0) {

            engagementScore =
                    ((double) answers / questions)
                            * 100;
        }

        return new EngagementResponse(
                questions,
                answers,
                engagementScore);
    }

    @Override
    public SentimentResponse analyzeSentiment(
            SentimentRequest request) {

        String prompt =
                """
                Analyze the sentiment of the following text.
                Return only one word:
                Positive
                Negative
                Neutral

                Text:
                """
                        + request.getText();

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                        + apiKey;

        Map<String, Object> body =
                Map.of(
                        "contents",
                        new Object[]{
                                Map.of(
                                        "parts",
                                        new Object[]{
                                                Map.of(
                                                        "text",
                                                        prompt)
                                        })
                        });

        try {

            String response =
                    webClient.post()
                            .uri(url)
                            .bodyValue(body)
                            .retrieve()
                            .bodyToMono(String.class)
                            .block();

            return new SentimentResponse(
                    response);

        } catch (Exception e) {

            return new SentimentResponse(
                    "Unable to analyze sentiment");
        }
    }
}