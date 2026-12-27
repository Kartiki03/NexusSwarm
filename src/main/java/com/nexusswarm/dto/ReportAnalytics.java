package com.nexusswarm.dto;

import java.util.List;
import java.util.Map;

public class ReportAnalytics {

    private long totalSkus;
    private int inStockPercent;
    private int lowStockPercent;
    private int critStockPercent;
    private List<Double> fulfillmentSpeed;
    private List<String> speedDays;
    private List<Map<String, Object>> topMovers;
    private List<Map<String, Object>> staffCompletion;

    public ReportAnalytics() {}

    public long getTotalSkus() { return totalSkus; }
    public void setTotalSkus(long totalSkus) { this.totalSkus = totalSkus; }

    public int getInStockPercent() { return inStockPercent; }
    public void setInStockPercent(int inStockPercent) { this.inStockPercent = inStockPercent; }

    public int getLowStockPercent() { return lowStockPercent; }
    public void setLowStockPercent(int lowStockPercent) { this.lowStockPercent = lowStockPercent; }

    public int getCritStockPercent() { return critStockPercent; }
    public void setCritStockPercent(int critStockPercent) { this.critStockPercent = critStockPercent; }

    public List<Double> getFulfillmentSpeed() { return fulfillmentSpeed; }
    public void setFulfillmentSpeed(List<Double> fulfillmentSpeed) { this.fulfillmentSpeed = fulfillmentSpeed; }

    public List<String> getSpeedDays() { return speedDays; }
    public void setSpeedDays(List<String> speedDays) { this.speedDays = speedDays; }

    public List<Map<String, Object>> getTopMovers() { return topMovers; }
    public void setTopMovers(List<Map<String, Object>> topMovers) { this.topMovers = topMovers; }

    public List<Map<String, Object>> getStaffCompletion() { return staffCompletion; }
    public void setStaffCompletion(List<Map<String, Object>> staffCompletion) { this.staffCompletion = staffCompletion; }
}
