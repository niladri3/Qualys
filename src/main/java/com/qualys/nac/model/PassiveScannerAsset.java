package com.qualys.nac.model;

import lombok.*;

import java.util.List;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
public class PassiveScannerAsset {

    private EventType eventType;

    private String leId;

    private String leAssetId;

    private Long assetId;

    private String assetUuid;

    private Long customerId;

    private String customerUuid;

    private String address;

    private String macAddress;

    private String hostname;

    private String netbiosName;

    private Long rxPkts;

    private Long txPkts;

    private Long rxBytes;

    private Long txBytes;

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

    private List<AssetStringAttribute> users;

}
