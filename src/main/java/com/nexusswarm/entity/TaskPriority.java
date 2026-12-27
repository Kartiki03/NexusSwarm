package com.nexusswarm.entity;

public enum TaskPriority {
    HIGH,
    MED,
    LOW;

    public static TaskPriority fromString(String val) {
        if (val == null) return MED;
        try {
            return TaskPriority.valueOf(val.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return MED;
        }
    }
}
