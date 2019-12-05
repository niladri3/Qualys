package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.DHCP;
import com.qualys.nac.model.discovery.EthernetIP;
import com.qualys.nac.model.discovery.Snmp;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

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
    private int port;
    private TCP tcp;
    private SSL ssl;
    private SYNACK synack;
    private HTTP http;
    private Map<String, DNS> dns;
    private SSH ssh;
    private Snmp snmp;
    private DHCP dhcp;
    private EthernetIP enip;
}
