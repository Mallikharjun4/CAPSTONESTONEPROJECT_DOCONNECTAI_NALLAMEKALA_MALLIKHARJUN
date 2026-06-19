package com.doconnectai.recommendation;

import org.springframework.stereotype.Service;

@Service
public class RecommendationServiceImpl
        implements RecommendationService {

    @Override
    public String predictTags(
            String title,
            String description) {

        String text =
                (title + " " + description)
                        .toLowerCase();

        StringBuilder tags =
                new StringBuilder();

        if (text.contains("spring"))
            tags.append("spring-boot,");

        if (text.contains("jwt"))
            tags.append("jwt,");

        if (text.contains("security"))
            tags.append("security,");

        if (text.contains("java"))
            tags.append("java,");

        if (text.contains("mysql"))
            tags.append("mysql,");

        if (text.contains("react"))
            tags.append("react,");

        if (text.contains("api"))
            tags.append("api,");

        if (tags.length() > 0) {
            tags.deleteCharAt(tags.length() - 1);
        }

        return tags.toString();
    }
}