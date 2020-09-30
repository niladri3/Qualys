package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DNP3 {

    private Map<String, AssetAttribute> vendorName;
    private Map<String, AssetAttribute> modelName;
    private Map<String, AssetAttribute> softwareVersion;
    private String hostname;
    private Map<String, AssetAttribute> deviceName;
    private Map<String, AssetAttribute> subset;
    private Map<String, AssetAttribute> conformance;
    private Map<String, AssetAttribute> secureAuthVersion;
    private Map<String, AssetAttribute> serialNumber;
    private Map<String, AssetAttribute> deviceId;
    private Map<String, AssetAttribute> location;
    private Map<String, AssetAttribute> hardwareVersion;

}
