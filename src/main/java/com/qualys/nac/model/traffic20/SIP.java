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
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SIP {
    private Map<String, AssetAttribute> sipURI;
    private Map<String, AssetAttribute> contact;
    private Map<String, AssetAttribute> xntGuid;
    private Map<String, AssetAttribute> phoneMac;
    private Map<String, AssetAttribute> userAgents;
    private Map<String, AssetAttribute> displayName;
    private Map<String, AssetAttribute> server;
}
