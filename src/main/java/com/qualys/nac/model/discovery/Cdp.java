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
public class Cdp {
    private Map<String, AssetAttribute> softwareVersion;

    private Map<String, AssetAttribute> platform;

    private Map<String, AssetMacaddressAttribute> portId;

    private Map<String, AssetAttribute> capabilities;
}
