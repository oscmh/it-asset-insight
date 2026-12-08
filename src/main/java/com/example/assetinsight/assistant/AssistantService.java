package com.example.assetinsight.assistant;

import com.example.assetinsight.asset.Asset;
import com.example.assetinsight.asset.AssetRepository;
import org.springframework.stereotype.Service;
import java.util.stream.Collectors;

@Service
public class AssistantService {
    private final CopilotStudioClient copilot;
    private final AssetRepository assets;
    public AssistantService(CopilotStudioClient copilot, AssetRepository assets) { this.copilot = copilot; this.assets = assets; }
    public AssistantReply ask(String question) {
        String context = assets.findAll().stream().map(this::safeSummary).collect(Collectors.joining("
"));
        String answer = copilot.ask(question, context);
        return new AssistantReply(answer, "Copilot Studio", true);
    }
    public boolean isConfigured() { return copilot.isConfigured(); }
    private String safeSummary(Asset a) {
        return "tag=" + a.getAssetTag() + ", name=" + a.getName() + ", category=" + a.getCategory()
                + ", status=" + a.getStatus() + ", location=" + (a.getLocation() == null ? "unspecified" : a.getLocation())
                + ", lastMaintenance=" + a.getLastMaintenanceDate();
    }
}
