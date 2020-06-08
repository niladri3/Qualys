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

    BACNET("bacnet"),

    ENIP("enip"),

    S7("s7"),

    PROFINET("pndcp"),

    PROFINET_DCE_RPC("pndcerpc"),

    LLDP("lldp"),

    MODBUS("modbus"),

    S7PLUS("s7plus"),

    NETBIOS("netbios"),

    CIP("cip"),

    UPnP("upnpData"),

    DNP3("dnp3"),

    MQTT("mqtt"),

    IEC104("iec104"),

    EMPTY_ENUM("");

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
            case "bacnet":
                return BACNET;
            case "enip":
                return ENIP;
            case "s7":
                return S7;
            case "pndcp":
                return PROFINET;
            case "pndcerpc":
                return PROFINET_DCE_RPC;
            case "lldp":
                return LLDP;
            case "netbios":
                return NETBIOS;
            case "modbus":
                return MODBUS;
            case "s7plus":
                return S7PLUS;
            case "cip":
                return CIP;
            case "upnpData":
                return UPnP;
            case "dnp3":
                return DNP3;
            case "mqtt":
                return MQTT;
            case "iec104":
                return IEC104;

            default:
                return null;
        }
    }
}
