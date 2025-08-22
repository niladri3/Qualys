package com.qualys.nac.model.caps;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.BaseAsset;
import com.qualys.nac.model.HostnameLearnt;
import com.qualys.nac.model.caps.protocol.DHCP;
import com.qualys.nac.model.caps.protocol.NetBIOS;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.NetworkInterface;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.collections4.CollectionUtils;
import org.apache.commons.lang3.StringUtils;

import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author prokade
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CAPSAsset extends BaseAsset {

    private String key;
    private String leAssetId;
    private String agentUuid;
    private EventType eventType;
    private Set<String> type;
    private List<String> dnsServers;
    private String hostname_source;

    private DHCP dhcp;
    private NetBIOS netbios;
    private Map<String, AssetAttribute> upnpData;
    private Map<String, AssetAttribute> mdns;
    private Map<String, AssetAttribute> wsdResponse;
    private Map<String, AssetAttribute> wsdHello;
    private Map<String, AssetAttribute> wsdProbeMatch;
    private Map<String, AssetAttribute> upnpResp;

    private Set<String> assetIds;
    private String oldAssetUuid;
    private Long timestamp;
    private String binaryVersion;

    private String agentDomainName;
    private Map<String, Object> protocolInfo;
    private String dnsSuffix;

    @JsonIgnore
    private boolean isDeleted;

    @JsonIgnore
    private boolean isAssetGettingProcessedInAssetFeed;

    @JsonIgnore
    private boolean isAssetUuidGotCreated;

    @JsonIgnore
    protected Map<String, HostnameLearnt> hostnames;

    @JsonIgnore
    protected Map<String, HostnameLearnt> cacheAllHostnames;

    @JsonIgnore
    protected Map<String, NetworkInterface> cacheAllNetworkInterfaces;

    @JsonIgnore
    protected List<String> ipv6Addresses;

    @Builder(builderMethodName = "CAPSAssetBuilder")
    public CAPSAsset(String customerUuid, String assetUuid, String address, String macAddress, String qcaCorrelationId, String hostname, String domainName,
                     Map<String, NetworkInterface> networkInterfaces, Set<String> gatewayIp, String networkUuid, Long firstSeen, Long assetFirstSeen,
                     Long lastSeen, Boolean isManaged, Long assetFirstSeenLastSynced, String hostname_source, boolean sendAssetFirstSeen, String key, String leAssetId, String agentUuid,
                     EventType eventType, Set<String> type, List<String> dnsServers, DHCP dhcp, NetBIOS netbios, Map<String, AssetAttribute> upnpData, Set<String> assetIds,
                     String oldAssetUuid, String agentDomainName, String dnsSuffix, Map<String, Object> protocolInfo) {
        super(customerUuid, assetUuid, address, macAddress, qcaCorrelationId, hostname, domainName, networkInterfaces, gatewayIp, networkUuid, firstSeen,
                assetFirstSeen, lastSeen, isManaged, assetFirstSeenLastSynced, sendAssetFirstSeen);
        this.key = key;
        this.leAssetId = leAssetId;
        this.agentUuid = agentUuid;
        this.eventType = eventType;
        this.type = type;
        this.dnsServers = dnsServers;
        this.dhcp = dhcp;
        this.netbios = netbios;
        this.upnpData = upnpData;
        this.assetIds = assetIds;
        this.oldAssetUuid = oldAssetUuid;
        this.agentDomainName = agentDomainName;
        this.dnsSuffix = dnsSuffix;
        this.protocolInfo = protocolInfo;
        this.hostname_source = hostname_source;
    }

    @JsonIgnore
    public Set<String> getAllAssetIds() {
        Set<String> assetIds = new HashSet<>();
        if (StringUtils.isNotEmpty(leAssetId))
            assetIds.add(leAssetId);
        if (!CollectionUtils.isEmpty(this.assetIds)) {
            assetIds.addAll(this.assetIds);
        }

        return assetIds;
    }

    @JsonIgnore
    public String getId() {
        return leAssetId;
    }

}
