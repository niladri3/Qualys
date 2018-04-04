package com.qualys.nac.model;

import lombok.*;
import java.util.Set;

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

    private Set<OperatingSystem> operatingSystems;

    private Set<AssetStringAttribute> httpUserAgents;

    private Set<AssetStringAttribute> httpServerAgents;

    private Set<L4Port> sourcePorts;

    private Set<L4Port> destPorts;

    private Boolean isDHCPRelay;

    private Boolean isDHCPServer;

    private Boolean isRouter;

    private Boolean isDNSServer;

    private Long firstSeen;

    private Long lastSeen;

    private Set<AssetStringAttribute> users;

}
