package com.qualys.nac.mgmt;

public enum HealthStatus {
    UP("UP"),
    DOWN("DOWN"),
    NOT_SUPPORTED("NOT_SUPPORTED"),
    WRONG_HEALTH_CHECK_CONFIGURATION("WRONG_HEALTH_CHECK_CONFIGURATION");

    private String value;

    HealthStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
