package com.nexusswarm.dto;

public class DashboardSummary {

    private long totalSkus;
    private long openOrders;
    private long lowStockAlerts;
    private long staffOnFloor;
    private long criticalAlerts;
    private long totalTasks;
    private long completedTasks;

    public DashboardSummary() {}

    public DashboardSummary(long totalSkus, long openOrders, long lowStockAlerts, long staffOnFloor, long criticalAlerts, long totalTasks, long completedTasks) {
        this.totalSkus = totalSkus;
        this.openOrders = openOrders;
        this.lowStockAlerts = lowStockAlerts;
        this.staffOnFloor = staffOnFloor;
        this.criticalAlerts = criticalAlerts;
        this.totalTasks = totalTasks;
        this.completedTasks = completedTasks;
    }

    public long getTotalSkus() { return totalSkus; }
    public void setTotalSkus(long totalSkus) { this.totalSkus = totalSkus; }

    public long getOpenOrders() { return openOrders; }
    public void setOpenOrders(long openOrders) { this.openOrders = openOrders; }

    public long getLowStockAlerts() { return lowStockAlerts; }
    public void setLowStockAlerts(long lowStockAlerts) { this.lowStockAlerts = lowStockAlerts; }

    public long getStaffOnFloor() { return staffOnFloor; }
    public void setStaffOnFloor(long staffOnFloor) { this.staffOnFloor = staffOnFloor; }

    public long getCriticalAlerts() { return criticalAlerts; }
    public void setCriticalAlerts(long criticalAlerts) { this.criticalAlerts = criticalAlerts; }

    public long getTotalTasks() { return totalTasks; }
    public void setTotalTasks(long totalTasks) { this.totalTasks = totalTasks; }

    public long getCompletedTasks() { return completedTasks; }
    public void setCompletedTasks(long completedTasks) { this.completedTasks = completedTasks; }
}
