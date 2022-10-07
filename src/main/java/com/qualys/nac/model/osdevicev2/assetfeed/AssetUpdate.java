package com.qualys.nac.model.osdevicev2.assetfeed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.traffic.SSL;
import com.qualys.nac.model.traffic20.DNS;
import com.qualys.nac.model.traffic20.SMTP;
import com.qualys.nac.model.traffic20.protocol.DHCP;
import com.qualys.nac.model.traffic20.protocol.HTTP;
import com.qualys.nac.model.traffic20.protocol.Kerberos;
import com.qualys.nac.model.traffic20.protocol.SIPAppProtocol;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetUpdate {

    private String address;
    private String hostname;
    private String macAddress;
    private String configuredFqdn;
    private Long discovered;
    private Integer port;
    private Boolean isServer;
    private Set<String> appProtocols;
    private ProtocolAttribute protocolsAttribute;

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
 *  Application layer protocol data ends here.
 *
 */

    /**
     * Since in the asset feed consumer all the traffic update message will be consolidated into single one there
     * is a chance of loosing the http which consists of correlationid, IOT device details.
     * For that reason another list has been maintained.
     */
    private List<HTTP> https;

}


