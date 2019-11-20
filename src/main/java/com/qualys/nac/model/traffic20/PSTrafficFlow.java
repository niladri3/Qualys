package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

/**
 * This contract represents messages from Passive Scanner Appliance to Passive Scanner Services as per Traffic2.0 contract.
 */

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PSTrafficFlow {

    private String leId;
    private Long firstFlowTimestamp;
    private Long lastFlowTimestamp;
    private int txBytes;
    private int txPkts;
    private int rxBytes;
    private int rxPkts;
    private String protocol;
    private int count;
    private Set<FlowType> flowTypes;
    private PSAsset client;
    private PSAsset server;

}
