package com.example.assetinsight.assistant;

import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/assistant")
public class AssistantController {
    private final AssistantService service;
    public AssistantController(AssistantService service) { this.service = service; }
    @PostMapping("/ask") public AssistantReply ask(@Valid @RequestBody AssistantRequest request) { return service.ask(request.question()); }
    @GetMapping("/status") public AssistantStatus status() { return new AssistantStatus(service.isConfigured()); }
    public record AssistantStatus(boolean configured) {}
}
