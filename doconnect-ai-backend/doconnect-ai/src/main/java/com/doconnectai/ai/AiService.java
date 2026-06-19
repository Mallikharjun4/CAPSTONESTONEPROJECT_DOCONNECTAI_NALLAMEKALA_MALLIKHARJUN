package com.doconnectai.ai;

public interface AiService {

    String generateAnswer(String question);

    String summarizeText(String text);

    String enhanceGrammar(String text);
}