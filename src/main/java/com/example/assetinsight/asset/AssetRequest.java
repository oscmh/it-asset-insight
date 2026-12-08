package com.example.assetinsight.asset;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record AssetRequest(
    @NotBlank @Size(max = 64) String assetTag,
    @NotBlank @Size(max = 160) String name,
    @NotBlank @Size(max = 80) String category,
    @NotNull AssetStatus status,
    @Size(max = 160) String assignedTo,
    @Size(max = 160) String location,
    LocalDate purchaseDate,
    LocalDate lastMaintenanceDate,
    @DecimalMin("0.00") @Digits(integer = 10, fraction = 2) BigDecimal purchaseValue
) {}
