package com.qualys.nac.model.traffic20;

import com.qualys.nac.model.EventType;
import com.qualys.nac.model.asset.Asset;
import com.qualys.nac.model.traffic20.FlowType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

/**
 * This contract is used to publish information about discovered client asset and server asset with traffic flow details to ITAM/ICS.
 */

@Data
@Builder
@AllArgsConstructor
public class AssetTraffic {

    private String leId;
    private String customerUuid;
    private String protocol;
    private Long txBytes;
    private Long txPkts;
    private Long rxBytes;
    private Long rxPkts;
    private Long timestamp;
    private EventType eventType;
    private Asset client;
    private Asset server;
    private FlowType flowType;
}
