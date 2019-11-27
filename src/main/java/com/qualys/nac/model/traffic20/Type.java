package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Type {
    HTTP("http"),

    SSL("ssl"),

    TCP("tcp"),

    SYNACK("synack"),

    DNS("dns"),

    SSH("ssh"),

    DHCP("dhcp"),

    SNMP("snmp"),

    BACNETIP("bacnetip"),

    ENIP("enip");

    Type(String type) {
        this.type = type;
    }

    private String type;

    @JsonValue
    public String getType() {
        return type;
    }

    @JsonCreator
    public static Type forValues(String type) {
        switch (type) {
            case "http":
                return HTTP;
            case "ssl":
                return SSL;
            case "tcp":
                return TCP;
            case "synack":
                return SYNACK;
            case "dns":
                return DNS;
            case "ssh":
                return SSH;
            case "dhcp":
                return DHCP;
            case "snmp":
                return SNMP;
            case "bacnetip":
                return BACNETIP;
            case "enip":
                return ENIP;

            default:
                return null;
        }
    }
}
