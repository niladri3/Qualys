package com.qualys.nac.model.discovery;

import com.qualys.nac.model.EventType;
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

    private String assetUuid;

    private String customerUuid;

    private String address;

    private String macAddress;

    private String hostname;

    private String netbiosName;

    private Set<OperatingSystem> probableOperatingSystems;

    private OperatingSystem operatingSystem;

    private Device device;

    private Set<Device> probableDevices;

    private Map<String, NetworkInterface> networkInterfaces;

    private Long firstSeen;

    private Long lastSeen;

    private Map<String, AssetAttribute> users;

}
