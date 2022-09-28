package com.qualys.nac.model.osdevicev2.assetfeed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetUpdate {

    public String address;
    public String hostname;
    public String macAddress;
    public String configuredFqdn;
    public String discovered;
    public Integer port;
    public Map<String,Object> protocolAttribute;
}
