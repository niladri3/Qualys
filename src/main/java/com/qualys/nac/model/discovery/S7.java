package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.traffic20.S7Component;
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
public class S7 {
    private Map<String, AssetAttribute> plcName;

    private Map<String, AssetAttribute> moduleName;

    private Map<String, AssetAttribute> plantName;

    private Map<String, AssetAttribute> oemName;

    private Map<String, AssetAttribute> serialNumber;

    private Map<String, AssetAttribute> moduleType;

    private Map<String, HWFWVersion> orderIds;

    private Map<String, AssetAttribute> sdcardInfo;

    private Map<String, AssetAttribute> mode;

    private Map<String, S7Component> components;

    private String hostname;
}
