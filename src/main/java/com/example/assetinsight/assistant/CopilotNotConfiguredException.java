package com.example.assetinsight.assistant;

public class CopilotNotConfiguredException extends RuntimeException {
    public CopilotNotConfiguredException() { super("Copilot Studio endpoint is not configured"); }
}
