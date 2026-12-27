package com.nexusswarm.entity;

public enum Role {
    ADMIN,
    MANAGER,
    STAFF;

    public static Role fromString(String val) {
        if (val == null) return STAFF;
        try {
            return Role.valueOf(val.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return STAFF;
        }
    }
}
