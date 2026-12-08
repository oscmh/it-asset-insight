package com.example.assetinsight.asset;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface AssetRepository extends JpaRepository<Asset, Long> {
    boolean existsByAssetTag(String assetTag);
    List<Asset> findByStatusOrderByAssetTagAsc(AssetStatus status);
}
