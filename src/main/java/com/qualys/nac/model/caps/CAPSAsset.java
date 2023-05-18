package com.qualys.nac.model.caps;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.BaseAsset;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.NetworkInterface;
import com.qualys.nac.model.caps.protocol.DHCP;
import lombok.AllArgsConstructor;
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
public class CAPSAsset extends BaseAsset {

    private String key;
    private String id;
    private String agentUuid;
    private EventType eventType;
    private Set<String> type;
    private List<String> dnsServers;
    private DHCP dhcp;
    private Map<String, AssetAttribute> upnpData;
    private Map<String, NetworkInterface> networkInterfaces;
    private Set<String> assetIds;

    public Set<String> getAllAssetIds() {
        Set<String> assetIds = new HashSet<>();
        if (StringUtils.isNotEmpty(id))
            assetIds.add(id);
        if (!CollectionUtils.isEmpty(this.assetIds)) {
            assetIds.addAll(this.assetIds);
        }

        return assetIds;
    }

}
