package com.qualys.nac.model.osdevicev2.assetfeed;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.UUID;

/**
 * This contract contains asset information respective .
 */

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PSTrafficAssetFeed {

    public UUID id;
    public String leId;
    public UUID leAssetId;
    public String assetUuid;
    public Event event;
    public String protocol;
    public Boolean isServer;
    public AssetUpdate update;
    /**
     * Timestamp when PsTrafficAssetFeed got published.
     */
    public Long timestamp;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
