package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Set;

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
    private Set<String> types;
    private PSAsset client;
    private PSAsset server;

}
