package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.qualys.nac.model.DeleteReason;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.asset.Asset;
import com.qualys.nac.model.traffic20.link.AssetLink;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

/**
 * This contract is used to publish information about discovered client asset and server asset with traffic flow details to ITAM/ICS.
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetTraffic {

    private String leId;
    //Whenever merge event comes between NPS and CAPS at that time agent
    private String agentUuid;
    private String customerUuid;
    private String protocol;
    private Long txBytes;
    private Long txPkts;
    private Long rxBytes;
    private Long rxPkts;
    private Long timestamp;
    private EventType eventType;
    private DeleteReason deleteReason;
    private AssetLink assetLink;
    private Asset client;
    private Asset server;
    private Set<String> subscriptions;
    private Set<String> appProtocols;
    private FlowType flowType;
    private String serverApplication;
    private Long firstFlowTimestamp;
    private Long lastFlowTimestamp;
    /**
     * Count of total flows between client and server.
     */
    private int count;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }

    //TODO remove this once nac service start sending OT device type (NORMAL/MODULE/COMPONENT) NPS-6777
    @JsonProperty
    public Asset getClient() {
        if (null != client && EventType.OS_UPDATE.equals(eventType)) {
            if (null == client.getSlotNo())
                client.setSlotNo(Integer.MIN_VALUE);

            if (null == client.getRackNo())
                client.setRackNo(Integer.MIN_VALUE);
        }
        return client;
    }

}
