package com.example.assetinsight.assistant;

public interface CopilotStudioClient {
    String ask(String question, String assetContext);
    boolean isConfigured();
}
