package com.qualys.nac.model.qcaps;

import com.qualys.nac.model.BaseAsset;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.NetworkInterface;
import com.qualys.nac.model.qcaps.protocol.DHCP;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * @author prokade
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class QCAAsset extends BaseAsset {

    private String key;
    private String id;
    private EventType eventType;
    private Set<String> type;
    private DHCP dhcp;
    private Map<String, AssetAttribute> upnpData;
    private Map<String, NetworkInterface> networkInterfaces;

}
