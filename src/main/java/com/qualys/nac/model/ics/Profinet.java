package com.qualys.nac.model.ics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Profinet {
    private String equipmentVendor;
    private String deviceId;
    private String vendorId;
    private String slot;
    private String orderId;
    private String hardwareVersion;
    private String firmwareVersion;
    private String serialNumber;
    private String description;
}
