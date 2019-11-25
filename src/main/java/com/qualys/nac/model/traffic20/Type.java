package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum Type {
    HTTP("http"),

    SSL("ssl"),

    TCP("tcp"),

    DNS("dns"),

    SSH("ssh");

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
        switch (type){
            case "http":
                return HTTP;
            case "ssl":
                return SSL;
            case "tcp":
                return TCP;
            case "dns":
                return DNS;
            case "ssh":
                return SSH;
            default:
                return null;
        }
    }
}
