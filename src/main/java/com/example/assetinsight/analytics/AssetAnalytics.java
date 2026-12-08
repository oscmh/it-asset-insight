package com.example.assetinsight.analytics;

import java.math.BigDecimal;
import java.util.Map;

public record AssetAnalytics(long totalAssets, Map<String, Long> assetsByStatus,
                             long assetsMissingMaintenanceDate, BigDecimal recordedPurchaseValue) {}
