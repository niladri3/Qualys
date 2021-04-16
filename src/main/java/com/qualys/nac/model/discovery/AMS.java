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
public class AMS {
    private Map<String, AMSDevice> devices;
    private Map<String, AssetAttribute> vendorName;
    private Map<String, AssetAttribute> majorVersion;
    private Map<String, AssetAttribute> minorVersion;
    private Map<String, AssetAttribute> versionBuild;
    private Map<String, AssetAttribute> deviceName;
    private Map<String, AssetAttribute> xmlData;

}
