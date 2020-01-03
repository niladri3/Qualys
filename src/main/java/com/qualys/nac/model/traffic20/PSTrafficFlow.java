package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Set;

/**
 * This contract represents messages from Passive Scanner Appliance to Passive Scanner Services as per Traffic2.0 contract.
 */

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PSTrafficFlow {

    private String leId;
    private Long firstFlowTimestamp;
    private Long lastFlowTimestamp;
    private EventType eventType;
    private Long txBytes;
    private Long txPkts;
    private Long rxBytes;
    private Long rxPkts;
    private String protocol;
    /**
     * Count of total flows between client and server.
     */
    private int count;
    private Set<Type> type;
    private PSAsset client;
    private PSAsset server;
    private FlowType flowType;
    /**
     * An application detected from the traffic data
     */
    private String serverApplication;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
