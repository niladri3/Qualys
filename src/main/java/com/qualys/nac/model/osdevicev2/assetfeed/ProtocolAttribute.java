package com.qualys.nac.model.osdevicev2.assetfeed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.AssetFingerprint;
import com.qualys.nac.model.discovery.AMS;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.discovery.Snmp;
import com.qualys.nac.model.osdevicev2.protocol.DHCP;
import com.qualys.nac.model.osdevicev2.protocol.NetBIOS;
import com.qualys.nac.model.traffic20.*;
import com.qualys.nac.model.traffic20.otprotocol.Telnet;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class ProtocolAttribute {

    private TCP tcp;
    private SSL ssl;
    /**
     * TCP Signatures of Server Asset are SynAck signatures.
     */
    private SYNACK synack;
    private HTTP http;
    private SSH ssh;
    private Snmp snmp;
    private DHCP dhcp;
    private SMTP smtp;
    private Browser browser;
    private Telnet telnet;

    private Map<String, Map<String, Object>> otProtocolAttributes;

    private Kerberos krb;
    private NetBIOS netBIOS;
    private AMS ams;
    private SIP sip;

    /**
     * UPnP signatures
     */
    private Map<String, AssetAttribute> upnpData;
    /**
     * After parsing upnpData this attribute is filled up.
     */
    private UPNP upnp;

    /**
     * Qualys Cloud Agent Correlation Id will be reported in this param
     */
    private String qcaCorrelationId;

    private Map<String, AssetAttribute> mdns;

    private Map<String, AssetFingerprint> wsdResponse;

    private Map<String, AssetFingerprint> wsdProbeMatch;

    private Map<String, AssetFingerprint> wsdHello;

    private Map<String, AssetFingerprint> upnpResponse;

    private Map<String, AssetFingerprint> upnpDiscovery;

    private Map<String,AssetFingerprint> upnpDiscoveryResponse;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }

//    public boolean isInventoried() {
//        return null != discovered && discovered > 0;
//    }

}
