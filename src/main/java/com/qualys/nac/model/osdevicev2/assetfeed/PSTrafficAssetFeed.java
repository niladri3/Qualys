package com.qualys.nac.model.osdevicev2.assetfeed;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * This contract contains asset information respective .
 */

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PSTrafficAssetFeed {

    public String id;
    public String leId;
    public String leAssetId;
    public String assetUuid;
    public Event event;
    public String protocol;
    public Long timestamp;
    public AssetUpdate update;

}
