package com.example.assetinsight.analytics;

import com.example.assetinsight.asset.Asset;
import com.example.assetinsight.asset.AssetRepository;
import com.example.assetinsight.asset.AssetStatus;
import org.springframework.stereotype.Service;
import java.math.BigDecimal;
import java.util.EnumMap;
import java.util.Map;

@Service
public class AnalyticsService {
    private final AssetRepository repository;
    public AnalyticsService(AssetRepository repository) { this.repository = repository; }
    public AssetAnalytics snapshot() {
        var assets = repository.findAll();
        Map<String, Long> counts = new java.util.LinkedHashMap<>();
        for (AssetStatus status : AssetStatus.values()) counts.put(status.name(), 0L);
        assets.forEach(a -> counts.compute(a.getStatus().name(), (k, v) -> v + 1));
        long missingMaintenance = assets.stream().filter(a -> a.getLastMaintenanceDate() == null).count();
        BigDecimal value = assets.stream().map(Asset::getPurchaseValue).filter(java.util.Objects::nonNull)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        return new AssetAnalytics(assets.size(), Map.copyOf(counts), missingMaintenance, value);
    }
}
