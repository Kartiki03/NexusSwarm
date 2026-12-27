package com.nexusswarm.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;

public class SkuRequest {

    @NotBlank(message = "SKU code is required")
    private String skuCode;

    @NotBlank(message = "Item name is required")
    private String name;

    @NotBlank(message = "Category is required")
    private String category;

    @NotBlank(message = "Zone is required")
    private String zone;

    @NotBlank(message = "Rack is required")
    private String rack;

    @NotNull(message = "Quantity is required")
    private Integer quantity;

    @NotNull(message = "Reorder threshold is required")
    private Integer reorderThreshold;

    private BigDecimal unitPrice = BigDecimal.ZERO;

    public SkuRequest() {}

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
    public void setQuantity(Integer quantity) { this.quantity = quantity; }

    public Integer getReorderThreshold() { return reorderThreshold; }
    public void setReorderThreshold(Integer reorderThreshold) { this.reorderThreshold = reorderThreshold; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }
}
