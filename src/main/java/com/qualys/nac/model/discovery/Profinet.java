package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Profinet {
    private Map<String, AssetAttribute> assetName;

    private Map<String, AssetAttribute> equipmentVendor;

    private Map<String, AssetAttribute> equipmentType;

    private Map<String, AssetAttribute> deviceId;

    private Map<String, AssetAttribute> vendorId;

    private Map<String, AssetAttribute> aliasNames;

    private Map<String, AssetAttribute> operatingSystem;

    private Map<String, AssetAttribute> firmwareSystem;

    private Map<String, AssetAttribute> chassisID;

    private List<String> rack;

    private Map<String, AssetAttribute> serialNumber;
}
