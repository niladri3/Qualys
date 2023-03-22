package com.qualys.nac.model.qcaps;

import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.qcaps.protocol.DHCP;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Set;

/**
 * @author prokade
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QCAAsset {

    private String key;
    private String id;
    private EventType eventType;
    private String networkUuid;
    private String ipAddress;
    private String hostname;
    private String macAddress;
    private String domainName;
    private Long firstSeen;
    private Long lastSeen;
    private Set<String> type;
    private Set<String> gatewayIp;
    private DHCP dhcp;
    private Map<String, AssetAttribute> upnpData;

}
