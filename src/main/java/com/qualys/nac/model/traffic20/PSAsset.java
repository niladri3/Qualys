package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.*;
import com.qualys.nac.model.traffic20.otprotocol.HoneywellCeentcomm;
import com.qualys.nac.model.traffic20.otprotocol.MetasysPrivateMessage;
import com.qualys.nac.model.traffic20.otprotocol.MicrosoftDiscoveryProtocol;
import com.qualys.nac.model.traffic20.otprotocol.Proconos;
import com.qualys.nac.model.traffic20.otprotocol.srtp.SRTP;
import com.qualys.nac.model.traffic20.protocol.CDP;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.*;

/**
 * This contract represents messages from Passive Scanner Appliance to Passive Scanner Services as per Traffic2.0 contract.
 */

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PSAsset {

    private UUID id;
    private String address;
    private String hostname;
    private String macAddress;
    private String domainName;
    private Long discovered;
    private Long lastSeen;
    private Long ipLastSeen;
    private Integer port;
    private String fqdn;
    private Set<String> gatewayIp;
    private Set<String> dnsServers;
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
    /**
     * OT protocol attributes
     */
    private EthernetIP enip;
    private CommonIndustrialProtocol cip;
    private S7 s7;
    private Profinet pndcp;
    private Profinet pndcerpc;
    private Lldp lldp;
    private Bacnet bacnet;
    private ModBus modbus;
    private S7Plus s7plus;
    private DNP3 dnp3;
    private MMS mms;
    private PCCC pccc;
    private Fox fox;
    private Fins fins;
    private SMB smb;
    private EtherCAT ethercat;
    private Melsoft melsoft;
    private DeltaV deltaV;
    private Crimson crimson;
    private CDP cdp;
    private Toyopuc toyopuc;
    private MicrosoftDiscoveryProtocol microsoftdiscoveryprotocol;
    private MetasysPrivateMessage metasysprivatemessage;
    private Proconos proconos;
    private HoneywellCeentcomm honeywellCeentcomm;
    private SRTP srtp;
    /**
     * Common for all new OT protocols
     */
    private Map<String, Object> otProtocol;

    private Kerberos krb;
    private NetBIOS netbios;
    private AMS ams;
    private SIP sip;

    /**
     * UPnP signatures
     */
    private Map<String, AssetAttribute> upnpData;

    /**
     * Qualys Cloud Agent Correlation Id will be reported in this param
     */
    private String qcaCorrelationId;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }

    public List<String> getGatewayIPList() {
        return null != gatewayIp ? new ArrayList<>(gatewayIp) : Collections.EMPTY_LIST;
    }

    public boolean isInventoried() {
        return null != discovered && discovered > 0;
    }
}
