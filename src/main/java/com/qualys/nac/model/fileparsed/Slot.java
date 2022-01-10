package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Slot {

    private Integer slotNo;
    private Integer trueSlotNo;
    private String catalogNumber;
    private String majorRevision;
    private String minorRevision;
    private String UUID;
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
    private String vendorName;
    private String slotWidth;
    private String gatewayIp;
    private String subnetMask;
    private String subnetMask1;
    private String subnetMask2;
}
