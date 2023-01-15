package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Browser {

    private String hostname;
    private Map<String, AssetAttribute> osVersion;
    private Map<String, AssetAttribute> serverType;
    private Map<String, AssetAttribute> protoVersion;
    private Map<String, AssetAttribute> domain;

}
