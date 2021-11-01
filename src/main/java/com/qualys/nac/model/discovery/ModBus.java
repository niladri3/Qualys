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
public class ModBus {

    private Map<String,AssetAttribute> vendorName;
    private Map<String,AssetAttribute> productCode;
    private Map<String,AssetAttribute> firmwareVersion;
    private Map<String,AssetAttribute> vendorUrl;
    private Map<String,AssetAttribute> productName;
    private Map<String,AssetAttribute> modelName;
    private Map<String,AssetAttribute> userApplicationName;
    private Map<String,AssetAttribute> hardwareId;

}
