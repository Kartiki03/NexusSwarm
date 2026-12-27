package com.nexusswarm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "skus")
public class Sku {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "SKU code is required")
    @Column(name = "sku_code", nullable = false, unique = true)
    private String skuCode;

    @NotBlank(message = "Item name is required")
    @Column(nullable = false)
    private String name;

    @NotBlank(message = "Category is required")
    @Column(nullable = false)
    private String category;

    @NotBlank(message = "Zone is required")
    @Column(nullable = false)
    private String zone;

    @NotBlank(message = "Rack is required")
    @Column(nullable = false)
    private String rack;

    @NotNull(message = "Quantity is required")
    @Column(nullable = false)
    private Integer quantity = 0;

    @NotNull(message = "Reorder threshold is required")
    @Column(name = "reorder_threshold", nullable = false)
    private Integer reorderThreshold = 100;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private SkuStatus status = SkuStatus.OK;

    @Column(name = "unit_price")
    private BigDecimal unitPrice = BigDecimal.ZERO;

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    public Sku() {}

    public Sku(String skuCode, String name, String category, String zone, String rack, Integer quantity, Integer reorderThreshold, BigDecimal unitPrice) {
        this.skuCode = skuCode;
        this.name = name;
        this.category = category;
        this.zone = zone;
        this.rack = rack;
        this.quantity = quantity;
        this.reorderThreshold = reorderThreshold;
        this.unitPrice = unitPrice != null ? unitPrice : BigDecimal.ZERO;
        this.status = SkuStatus.calculateStatus(quantity, reorderThreshold);
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    @PreUpdate
    public void updateStatusAndTimestamp() {
        this.status = SkuStatus.calculateStatus(this.quantity != null ? this.quantity : 0, this.reorderThreshold != null ? this.reorderThreshold : 0);
        this.updatedAt = LocalDateTime.now();
        if (this.createdAt == null) {
            this.createdAt = LocalDateTime.now();
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getSkuCode() { return skuCode; }
    public void setSkuCode(String skuCode) { this.skuCode = skuCode; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }

    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }

    public String getRack() { return rack; }
    public void setRack(String rack) { this.rack = rack; }

    public Integer getQuantity() { return quantity; }
    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
        this.status = SkuStatus.calculateStatus(this.quantity != null ? this.quantity : 0, this.reorderThreshold != null ? this.reorderThreshold : 0);
    }

    public Integer getReorderThreshold() { return reorderThreshold; }
    public void setReorderThreshold(Integer reorderThreshold) {
        this.reorderThreshold = reorderThreshold;
        this.status = SkuStatus.calculateStatus(this.quantity != null ? this.quantity : 0, this.reorderThreshold != null ? this.reorderThreshold : 0);
    }

    public SkuStatus getStatus() { return status; }
    public void setStatus(SkuStatus status) { this.status = status; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
