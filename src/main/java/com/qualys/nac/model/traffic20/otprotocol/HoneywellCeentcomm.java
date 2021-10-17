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
public class HoneywellCeentcomm {

    private Map<String, AssetAttribute> applicationVersion;
    private Map<String, AssetAttribute> bootVersion;
    private Map<String, AssetAttribute> controllerMac;
    private Map<String, AssetAttribute> deviceType;
    private Map<String, AssetAttribute> serialNumber;
    private Map<String, AssetAttribute> vendorName;
}
