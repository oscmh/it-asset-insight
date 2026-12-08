package com.example.assetinsight.asset;

import com.example.assetinsight.common.ConflictException;
import com.example.assetinsight.common.NotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@Transactional
public class AssetService {
    private final AssetRepository repository;
    public AssetService(AssetRepository repository) { this.repository = repository; }

    @Transactional(readOnly = true)
    public List<Asset> list(AssetStatus status) {
        return status == null ? repository.findAll() : repository.findByStatusOrderByAssetTagAsc(status);
    }
    @Transactional(readOnly = true)
    public Asset get(Long id) { return repository.findById(id).orElseThrow(() -> new NotFoundException("Asset " + id + " was not found")); }
    public Asset create(AssetRequest request) {
        if (repository.existsByAssetTag(request.assetTag())) throw new ConflictException("Asset tag already exists");
        return repository.save(from(request));
    }
    public Asset update(Long id, AssetRequest request) {
        Asset asset = get(id);
        if (!asset.getAssetTag().equals(request.assetTag()) && repository.existsByAssetTag(request.assetTag()))
            throw new ConflictException("Asset tag already exists");
        apply(asset, request);
        return repository.save(asset);
    }
    public void delete(Long id) { repository.delete(get(id)); }
    private Asset from(AssetRequest r) { return new Asset(r.assetTag(), r.name(), r.category(), r.status(), r.assignedTo(), r.location(), r.purchaseDate(), r.lastMaintenanceDate(), r.purchaseValue()); }
    private void apply(Asset a, AssetRequest r) {
        a.setAssetTag(r.assetTag()); a.setName(r.name()); a.setCategory(r.category()); a.setStatus(r.status());
        a.setAssignedTo(r.assignedTo()); a.setLocation(r.location()); a.setPurchaseDate(r.purchaseDate());
        a.setLastMaintenanceDate(r.lastMaintenanceDate()); a.setPurchaseValue(r.purchaseValue());
    }
}
