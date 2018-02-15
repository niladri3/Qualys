package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerAsset {

    private String leId;

    private String leAssetId;

    private Long assetId;

    private String assetUuid;

    private Long customerId;

    private String customerUuid;

    private String address;

    private String macAddress;

    private String hostname;

    private List<OperatingSystem> operatingSystems;

    private List<AssetStringAttribute> httpUserAgents;

    private List<AssetStringAttribute> httpServerAgents;

    private List<L4Port> sourcePorts;

    private List<L4Port> destPorts;

    private Boolean isDHCPRelay;

    private Boolean isDHCPServer;

    private Boolean isRouter;

    private Boolean isDNSServer;

    private Long firstSeen;

    private Long lastSeen;

}
