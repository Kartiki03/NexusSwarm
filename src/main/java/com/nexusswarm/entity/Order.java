package com.nexusswarm.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Order number is required")
    @Column(name = "order_number", nullable = false, unique = true)
    private String orderNumber;

    @NotBlank(message = "Customer name is required")
    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @Column(name = "total_items", nullable = false)
    private Integer totalItems = 1;

    @Column(name = "total_value")
    private String totalValue;

    @Column(name = "total_amount")
    private Double totalAmount = 0.0;

    @Column(nullable = false)
    private Integer stage = 0; // 0: Placed, 1: Picking, 2: Packed, 3: Ready, 4: Dispatched

    private String eta = "Today, 5:00pm";

    @Column(name = "created_at", updatable = false)
    private LocalDateTime createdAt = LocalDateTime.now();

    @Column(name = "updated_at")
    private LocalDateTime updatedAt = LocalDateTime.now();

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private List<OrderItem> items = new ArrayList<>();

    public Order() {}

    public Order(String orderNumber, String customerName, Integer totalItems, String totalValue, Integer stage, String eta) {
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.totalItems = totalItems != null ? totalItems : 1;
        setTotalValue(totalValue);
        this.stage = stage != null ? stage : 0;
        this.eta = eta != null ? eta : "Today";
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
    }

    @PrePersist
    @PreUpdate
    public void syncValues() {
        if (this.totalValue == null && this.totalAmount != null) {
            this.totalValue = "₹" + String.format("%,.0f", this.totalAmount);
        } else if (this.totalValue != null && (this.totalAmount == null || this.totalAmount == 0.0)) {
            try {
                String clean = this.totalValue.replaceAll("[^0-9.]", "");
                if (!clean.isEmpty()) {
                    this.totalAmount = Double.parseDouble(clean);
                }
            } catch (Exception ignored) {}
        }
        if (this.totalAmount == null) {
            this.totalAmount = 0.0;
        }
        if (this.totalValue == null) {
            this.totalValue = "₹0";
        }
        this.updatedAt = LocalDateTime.now();
    }

    public boolean advanceStage() {
        if (this.stage != null && this.stage < 4) {
            this.stage++;
            if (this.stage == 4) {
                this.eta = "Dispatched";
            }
            this.updatedAt = LocalDateTime.now();
            return true;
        }
        return false;
    }

    public String getStageName() {
        switch (this.stage != null ? this.stage : 0) {
            case 0: return "Placed";
            case 1: return "Picking";
            case 2: return "Packed";
            case 3: return "Ready";
            case 4: return "Dispatched";
            default: return "Unknown";
        }
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Integer getTotalItems() { return totalItems; }
    public void setTotalItems(Integer totalItems) { this.totalItems = totalItems; }

    public String getTotalValue() { return totalValue; }
    public void setTotalValue(String totalValue) {
        this.totalValue = totalValue;
        if (totalValue != null) {
            try {
                String clean = totalValue.replaceAll("[^0-9.]", "");
                if (!clean.isEmpty()) {
                    this.totalAmount = Double.parseDouble(clean);
                }
            } catch (Exception ignored) {}
        }
    }

    public Double getTotalAmount() { return totalAmount; }
    public void setTotalAmount(Double totalAmount) {
        this.totalAmount = totalAmount;
        if (totalAmount != null && (this.totalValue == null || this.totalValue.isEmpty())) {
            this.totalValue = "₹" + String.format("%,.0f", totalAmount);
        }
    }

    public Integer getStage() { return stage; }
    public void setStage(Integer stage) {
        this.stage = stage;
        if (stage != null && stage == 4) {
            this.eta = "Dispatched";
        }
        this.updatedAt = LocalDateTime.now();
    }

    public String getEta() { return eta; }
    public void setEta(String eta) { this.eta = eta; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }

    public LocalDateTime getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }
}
