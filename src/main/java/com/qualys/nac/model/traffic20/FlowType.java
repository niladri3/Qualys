package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum FlowType {
    HTTP("http"),

    SSL("ssl"),

    TCP("tcp"),

    DNS("dns"),

    SSH("ssh");

    FlowType(String flowType) {
        this.flowType = flowType;
    }

    private String flowType;

    @JsonValue
    public String getFlowType() {
        return flowType;
    }

    @JsonCreator
    public static FlowType forValues(String flowTypeName) {
        for (FlowType flowType : FlowType.values()) {
            if (flowType.flowType.equals(flowTypeName)) {
                return flowType;
            }
        }
        return null;
    }
}
