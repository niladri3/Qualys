package com.qualys.nac.model;

import com.qualys.nac.model.discovery.NetworkInterface;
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
public class BaseAsset {
    protected String customerUuid;
    protected String assetUuid;
    protected String address;
    protected String macAddress;
    protected String qcaCorrelationId;
    protected String hostname;
    protected String domainName;
    protected Map<String, NetworkInterface> networkInterfaces;
    private Set<String> gatewayIp;
    protected String networkUuid;
    protected Long firstSeen;
    private Long assetFirstSeen;
    protected Long lastSeen;
    protected Boolean isManaged;
}
