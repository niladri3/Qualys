package com.qualys.nac.model.traffic20.protocol;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.CDPMacAddressPortId;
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
public class CDP {
    private Map<String, AssetAttribute> softwareVersion;

    private Map<String, AssetAttribute> platform;

    private Map<String, CDPMacAddressPortId> portInfo;

    private Map<String, AssetAttribute> capabilities;

    private String hostname;

    private Map<String, AssetAttribute> vendorName;

    private Map<String, AssetAttribute> vtpDomain;

    private Map<String, AssetAttribute> deviceId;
}
