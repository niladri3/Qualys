package com.qualys.nac.model;

import lombok.*;

import java.util.Map;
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

    private Set<OperatingSystem> operatingSystems;

    private Map<String, AssetAttribute> httpUserAgents;

    private Map<String, AssetAttribute> httpServerAgents;

    private Map<String, NetworkInterface> networkInterfaces;

    private Long firstSeen;

    private Long lastSeen;

    private Map<String, AssetAttribute> users;

}
