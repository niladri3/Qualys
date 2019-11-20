package com.qualys.nac.model.ics;

import com.qualys.nac.model.EventType;
import com.qualys.nac.model.asset.Asset;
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
    private int txBytes;
    private int txPkts;
    private int rxBytes;
    private int rxPkts;
    private Long timestamp;
    private EventType eventType;
    private Asset client;
    private Asset server;

}
