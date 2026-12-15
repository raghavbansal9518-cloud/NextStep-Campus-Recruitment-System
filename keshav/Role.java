package com.nextstep.model;

public enum Role {
    STUDENT,
    PLACEMENT_OFFICER;

    public static Role fromString(String roleStr) {
        if (roleStr == null) {
            throw new IllegalArgumentException("Role cannot be null");
        }
        return Role.valueOf(roleStr.trim().toUpperCase());
    }
}
