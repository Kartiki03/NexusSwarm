package com.nexusswarm.entity;

public enum SkuStatus {
    OK,
    LOW,
    CRIT;

    public static SkuStatus calculateStatus(int quantity, int reorderThreshold) {
        if (reorderThreshold <= 0) return OK;
        if (quantity <= (reorderThreshold / 2)) {
            return CRIT;
        } else if (quantity <= reorderThreshold) {
            return LOW;
        } else {
            return OK;
        }
    }
}
