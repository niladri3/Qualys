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
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UPnPDiscovery {

    private String leId;

    private String leAssetId;

    private String assetId;

    private String assetUuid;

    private Map<String, AssetAttribute> ssdpUserAgents;

    private Map<String, AssetAttribute> ssdpServerAgents;

    private Map<String, UrlDetails> infoUrls;

    private String uuid;

}
