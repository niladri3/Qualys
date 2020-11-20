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
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Fox {
    private String hostname;
    private Map<String, AssetAttribute> brandName;
    private Map<String, AssetAttribute> foxVersion;
    private Map<String, AssetAttribute> appType;
    private Map<String, AssetAttribute> softwareVersion;
    private Map<String, AssetAttribute> jvmName;
    private Map<String, AssetAttribute> jvmVersion;
    private Map<String, AssetAttribute> osName;
    private Map<String, AssetAttribute> osVersion;
    private Map<String, AssetAttribute> stationName;
    private Map<String, AssetAttribute> hostId;
    private Map<String, AssetAttribute> jvmUuid;
    private Map<String, AssetAttribute> productCode;
    private Map<String, AssetAttribute> hostModel;

}