package com.qualys.nac.model.traffic20.enip;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class CipSlot {
    private Integer slotNo;

    private Map<String, AssetAttribute> vendorId;

    private Map<String, AssetAttribute> itemRevision;

    private Map<String, AssetAttribute> assignedName;

    private Map<String, AssetAttribute> assignedDescription;

    private Map<String, AssetAttribute> geographicLocation;

    private Map<String, AssetAttribute> deviceType;

    private Map<String, AssetAttribute> productName;

    private Map<String, AssetAttribute> productCode;

    private Map<String, AssetAttribute> serialNumber;

    private Map<String, AssetAttribute> hardwareVersion;

    private Map<String, AssetAttribute> status;

    private Map<String, AssetAttribute> deviceCurrentState;
}
