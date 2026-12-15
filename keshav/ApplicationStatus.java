package com.nextstep.model;

public enum ApplicationStatus {
    APPLIED,
    SHORTLISTED,
    SELECTED,
    REJECTED;

    public static ApplicationStatus fromString(String statusStr) {
        if (statusStr == null) {
            throw new IllegalArgumentException("Status cannot be null");
        }
        return ApplicationStatus.valueOf(statusStr.trim().toUpperCase());
    }
}
