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
public class Bacnet {

    private Map<String, AssetAttribute> vendorId;
    private Map<String, AssetAttribute> firmwareVersion;
    private Map<String, AssetAttribute> modelName;
    private Map<String, AssetAttribute> deviceId;
    private Map<String, AssetAttribute> deviceName;
    private Map<String, AssetAttribute> softwareVersion;
    private Map<String, AssetAttribute> systemStatus;
    private Map<String, AssetAttribute> vendorName;
    private List<Integer> networkNumbers;
    private Map<String, AssetAttribute> dataLinkType;
    private Map<String, AssetAttribute> physicalMacLen;
    private Map<String, AssetAttribute> physicalMac;
    private Map<String, AssetAttribute> deviceType;
    private String hostname;
    private Map<String, AssetAttribute> serialNumber;
    private Map<String, AssetAttribute> uuid;

}
