package com.qualys.nac.model.traffic20.otprotocol;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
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
public class MicrosoftDiscoveryProtocol {

    private Map<String, AssetAttribute> vendorName;
    private Map<String, AssetAttribute> firmwareVersion;
    private Map<String, AssetAttribute> osVersion;
    private Map<String, AssetAttribute> modelNumber;
    private String deviceType;
    private String hostname;

}
