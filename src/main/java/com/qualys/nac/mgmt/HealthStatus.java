package com.qualys.nac.mgmt;

public enum HealthStatus {
    UP("UP"),
    DOWN("DOWN");

    private String value;

    HealthStatus(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }
}
