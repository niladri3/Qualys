package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class EthernetIP {

    private Map<String, AssetAttribute> vendorId;

    private Map<String, AssetAttribute> itemRevision;

    private Map<String, AssetAttribute> deviceType;

    private Map<String, AssetAttribute> productName;

    private Map<String, AssetAttribute> productCode;

    private Map<String, Set<String>> rack;

    private Map<String, AssetAttribute> serialNumber;

    private Map<String, AssetAttribute> hardwareVersion;
}
