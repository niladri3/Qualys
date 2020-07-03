package com.qualys.nac.model.asset;

import com.qualys.nac.model.EventType;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.NetworkInterface;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.model.traffic20.Type;
import lombok.*;

import java.util.Map;
import java.util.Set;

/**
 * This data type is used to publish information such Asset Discovery, IPRleaase and OS/Device prediction details to ITAM, .
 */

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
public class Asset {

    private EventType eventType;

    private String leId;

    private String assetUuid;

    private String customerUuid;

    private String address;

    private String macAddress;

    private String hostname;

    private String domainName;

    private String netbiosName;

    private Set<Type> appProtocols;

    private Set<OperatingSystem> probableOperatingSystems;

    private OperatingSystem operatingSystem;

    private Device device;

    private Set<Device> probableDevices;

    private Map<String, NetworkInterface> networkInterfaces;

    private Set<String> gatewayIp;

    private Long firstSeen;

    private Long lastSeen;

    private Map<String, AssetAttribute> users;

    private Boolean isManaged;

    private Long assetFirstSeen;

    private Feedback feedback;

    private Set<String> labels;

    private Set<Long> tagIds;

    private Set<String> ipAddresses;

    private Boolean isInventoried;

    private Integer port;

    //PSC-3504
    private String cookedUp;
}
