package com.qualys.nac.model.caps;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.BaseAsset;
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
    private String dnsSuffix;

    @JsonIgnore
    private boolean isDeleted;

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
