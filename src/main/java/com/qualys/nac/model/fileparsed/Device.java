package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.Map;

import static com.qualys.nac.util.IPAddressUtil.setNullIPForAllZeros;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)

public class Device {
    private String catalogNumber;
    private String majorRevision;
    private String minorRevision;
    private String uuid;
    private String moduleName;
    private String deviceType;
    private String ipAddress;
    private String manufacturer;
    private Map<String, String> extensionAttrs;
    private Map<String, Rack> racks;
    private Map<String, Component> components;
    private String firmwareVersion;
    private String firmwareRevision;
    private String subnetMask;
    private String gatewayIp;
    private String modelName;
    private String ipAddress1;
    private String ipAddress2;
    private String subnetMask1;
    private String subnetMask2;
    private String serialNumber;
    private String macAddress;

    public String getIpAddress() {
        return setNullIPForAllZeros(ipAddress);
    }

    public String getIpAddress1() {
        return setNullIPForAllZeros(ipAddress1);
    }

    public String getIpAddress2() {
        return setNullIPForAllZeros(ipAddress2);
    }
}
