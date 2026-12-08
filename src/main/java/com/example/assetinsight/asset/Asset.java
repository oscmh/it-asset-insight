package com.example.assetinsight.asset;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.Instant;

@Entity
@Table(name = "assets", indexes = {
    @Index(name = "idx_assets_status", columnList = "status"),
    @Index(name = "idx_assets_assignee", columnList = "assigned_to")
})
public class Asset {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "asset_tag", nullable = false, unique = true, length = 64)
    private String assetTag;
    @Column(nullable = false, length = 160)
    private String name;
    @Column(nullable = false, length = 80)
    private String category;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 24)
    private AssetStatus status;
    @Column(name = "assigned_to", length = 160)
    private String assignedTo;
    @Column(length = 160)
    private String location;
    private LocalDate purchaseDate;
    private LocalDate lastMaintenanceDate;
    @Column(precision = 12, scale = 2)
    private BigDecimal purchaseValue;
    @Column(nullable = false, updatable = false)
    private Instant createdAt;
    @Column(nullable = false)
    private Instant updatedAt;

    protected Asset() {}
    public Asset(String assetTag, String name, String category, AssetStatus status, String assignedTo,
                 String location, LocalDate purchaseDate, LocalDate lastMaintenanceDate, BigDecimal purchaseValue) {
        this.assetTag = assetTag; this.name = name; this.category = category; this.status = status;
        this.assignedTo = assignedTo; this.location = location; this.purchaseDate = purchaseDate;
        this.lastMaintenanceDate = lastMaintenanceDate; this.purchaseValue = purchaseValue;
    }
    @PrePersist void onCreate() { createdAt = Instant.now(); updatedAt = createdAt; }
    @PreUpdate void onUpdate() { updatedAt = Instant.now(); }
    public Long getId() { return id; }
    public String getAssetTag() { return assetTag; }
    public void setAssetTag(String assetTag) { this.assetTag = assetTag; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public AssetStatus getStatus() { return status; }
    public void setStatus(AssetStatus status) { this.status = status; }
    public String getAssignedTo() { return assignedTo; }
    public void setAssignedTo(String assignedTo) { this.assignedTo = assignedTo; }
    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }
    public LocalDate getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(LocalDate purchaseDate) { this.purchaseDate = purchaseDate; }
    public LocalDate getLastMaintenanceDate() { return lastMaintenanceDate; }
    public void setLastMaintenanceDate(LocalDate lastMaintenanceDate) { this.lastMaintenanceDate = lastMaintenanceDate; }
    public BigDecimal getPurchaseValue() { return purchaseValue; }
    public void setPurchaseValue(BigDecimal purchaseValue) { this.purchaseValue = purchaseValue; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
