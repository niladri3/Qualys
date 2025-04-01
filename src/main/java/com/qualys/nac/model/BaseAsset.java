package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.NetworkInterface;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.lang3.StringUtils;

import java.util.Map;
import java.util.Set;

import static com.qualys.nac.util.NACConstants.DOT;

/**
 * @author prokade
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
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
    protected Long assetFirstSeenLastSynced;

    @JsonIgnore
    protected boolean sendAssetFirstSeen;

    @JsonIgnore
    public String getFqdn() {
        if (StringUtils.isEmpty(hostname) || StringUtils.isEmpty(domainName))
            return null;


        if (hostname.toLowerCase().endsWith(domainName.toLowerCase()))
            return hostname.toLowerCase();

        return (hostname + DOT + domainName).toLowerCase();
    }
}
