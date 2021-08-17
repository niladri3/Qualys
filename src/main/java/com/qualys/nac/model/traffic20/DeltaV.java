package com.qualys.nac.model.traffic20;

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
public class DeltaV {

    private String hostname;
    private Map<String, AssetAttribute> firmware;
    private Map<String, AssetAttribute> hardwareRevision;
    private Map<String, AssetAttribute> partNumber;
    private Map<String, AssetAttribute> nodeNumber;
    private Map<String, AssetAttribute> vendorName;
    private Map<String, AssetAttribute> modelName;

}
