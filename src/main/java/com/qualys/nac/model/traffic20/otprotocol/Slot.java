package com.qualys.nac.model.traffic20.otprotocol;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Slot {
    private Integer slotNo;

    private String orderId;
    private String serialNumber;
    private String vendorId;
    private String hardwareVersion;
    private String firmwareVersion;
    private String location;
    private String function;
    private String installationDate;
    private String description;
    private String relationship;
    private String modelName;
    private String model;
    private String firmwarePatch;
    private String bootVersion;
    private String bootPatch;
}
