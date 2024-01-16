package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.traffic.SSL;
import com.qualys.nac.model.traffic20.protocol.DHCP;
import com.qualys.nac.model.traffic20.protocol.HTTP;
import com.qualys.nac.model.traffic20.protocol.Kerberos;
import com.qualys.nac.model.traffic20.protocol.SIPAppProtocol;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

import static com.qualys.nac.util.NACConstants.ASSET_MAP_KEY_SEPARATOR;

/**
 * This contract represents messages from Passive Scanner Appliance to Passive Scanner Services as per Traffic2.0 contract.
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PSTrafficFlow {

    private UUID id;
    private Long timestamp;
    private String leId;
    private Long firstFlowTimestamp;
    private Long lastFlowTimestamp;
    private EventType eventType;

    /**
     * Reason for IP Release
     */
    private String reason;

    private Long txBytes;
    private Long txPkts;
    private Long rxBytes;
    private Long rxPkts;
    private String protocol;
    /**
     * Count of total flows between client and server.
     */
    private int count;
    private Set<String> type;
    private PSAsset client;
    private PSAsset server;
    private FlowType flowType;
    /**
     * An application detected from the traffic data
     */
    private String serverApplication;

    /**
     * Application layer protocol data starts here.
     */
    private SSL ssl;
    private HTTP http;
    // Key in following dns map is DNS Query
    private Map<String, DNS> dns;
    private DHCP dhcp;
    private Kerberos krb;
    private SMTP smtp;
    /**
     * Session Initiation Protocol
     */
    private SIPAppProtocol sip;

    /**
     * Application layer protocol data ends here.
     */

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }

    public Set<String> getType() {
        return null == type ? type : type.stream().filter(Objects::nonNull).collect(Collectors.toSet());
    }

    public String getClientKey() {
        if (EventType.RELEASE_IP.equals(eventType))
            return null == client || null == client.getId() ? null : client.getId().toString() + ASSET_MAP_KEY_SEPARATOR + eventType + client.getAddress();
        return null == client || null == client.getId() ? null : client.getId().toString() + ASSET_MAP_KEY_SEPARATOR + eventType;
    }

    public String getServerKey() {
        if (EventType.RELEASE_IP.equals(eventType))
            return null == server || null == server.getId() ? null : server.getId().toString() + ASSET_MAP_KEY_SEPARATOR + eventType + server.getAddress();
        return null == server || null == server.getId() ? null : server.getId().toString() + ASSET_MAP_KEY_SEPARATOR + eventType;
    }
}
