package com.nexusswarm.dto;

import jakarta.validation.constraints.NotBlank;

public class OrderRequest {

    private String orderNumber;

    @NotBlank(message = "Customer name is required")
    private String customerName;

    private Integer totalItems = 1;

    @NotBlank(message = "Total value is required")
    private String totalValue;

    private Integer stage = 0;

    private String eta = "Today, 5:00pm";

    public OrderRequest() {}

    public String getOrderNumber() { return orderNumber; }
    public void setOrderNumber(String orderNumber) { this.orderNumber = orderNumber; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Integer getTotalItems() { return totalItems; }
    public void setTotalItems(Integer totalItems) { this.totalItems = totalItems; }

    public String getTotalValue() { return totalValue; }
    public void setTotalValue(String totalValue) { this.totalValue = totalValue; }

    public Integer getStage() { return stage; }
    public void setStage(Integer stage) { this.stage = stage; }

    public String getEta() { return eta; }
    public void setEta(String eta) { this.eta = eta; }
}
