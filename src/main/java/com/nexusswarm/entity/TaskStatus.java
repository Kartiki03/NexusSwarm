package com.nexusswarm.entity;

public enum TaskStatus {
    TODO,
    DOING,
    DONE;

    public TaskStatus getNext() {
        if (this == TODO) return DOING;
        if (this == DOING) return DONE;
        return DONE;
    }

    public static TaskStatus fromString(String val) {
        if (val == null) return TODO;
        try {
            return TaskStatus.valueOf(val.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return TODO;
        }
    }
}
