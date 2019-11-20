package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HTTP {

    private String host;
    private String uri;
    private Map<String, AssetAttribute> userAgents;
    private String xforwardedFor;

}
