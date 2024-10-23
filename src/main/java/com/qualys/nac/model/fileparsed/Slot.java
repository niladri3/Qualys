package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.util.NACConstants;
import lombok.*;
import org.apache.commons.lang3.StringUtils;

import java.util.Map;

import static com.qualys.nac.util.IPAddressUtil.setNullIPForAllZeros;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Slot {

    private Integer slotNo;
    private Integer trueSlotNo;
    private String catalogNumber;
    private String majorRevision;
    private String minorRevision;
    private String uuid;
    private String moduleName;
    private String deviceType;
    private Map<String, String> extensionAttrs;
    private String manufacturer;
    private String relationship;
    private String ipAddress;
    private String ipAddress1;
    private String ipAddress2;
    private String firmwareRevision;
    private String firmwareVersion;
    private String modelName;
    private String slotWidth;
    private String gatewayIp;
    private String subnetMask;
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
