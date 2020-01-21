package com.qualys.nac.model.ics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.traffic20.Type;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

/**
 * Output of Operating System and Device prediction which is published to
 * OTMS (OT Mapping Service) from nac-asset-service.
 */
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OTDeviceAndOperatingSystem {
    private String customerUuid;
    private String leId;
    private String assetUuid;
    private Long timestamp;
    private EventType eventType;
    private String description;
    private String firmwareVersion;
    private Type protocol;
    private String hardwareVersion;
    private String orderId;
    private String vendorName;
    private String vendorId;
    private String moduleType;
    private String moduleName;
    private String deviceCode;
    private Integer slotNo;
    private Integer rackNo;
    private String operatingSystemName;
    private String deviceBrandName;
    private String deviceModelName;
    private String deviceType;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
