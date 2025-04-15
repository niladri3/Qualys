package com.qualys.nac.model.osdevicev2.assetfeed;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.DeleteReason;
import com.qualys.nac.model.Source;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;
import java.util.UUID;

/**
 * This contract contains asset information respective .
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PSTrafficAssetFeed {

    private UUID id;

    private Source source;
    private Set<Source> sources;
    /**
     * For source NPS leId,leAssetId will be present
     */
    private String leId;
    private String leAssetId;
    /**
     * For source CAPS agentId,assetId,customerUuid will be present
     */
    private String agentUuid;
    private String assetId;
    private String customerUuid;

    private String assetUuid;
    private Event event;
    private String protocol;
    private Boolean isServer;
    private AssetUpdate update;
    private Boolean isManaged;
    private String assetToBeDeleted;
    private DeleteReason deleteReason;
    /**
     * Timestamp when PsTrafficAssetFeed got published.
     */
    private Long timestamp;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
