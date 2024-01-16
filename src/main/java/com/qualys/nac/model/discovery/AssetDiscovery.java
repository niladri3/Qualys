package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;
import java.util.Set;

@lombok.Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AssetDiscovery {

    private EventType eventType;

    private String leAssetId;

    private String address;

    private String macAddress;

    private String hostname;

    private String domainName;

    //TCP IP fingerprints

    private Map<String, AssetAttribute> ipTcpUdpSignatures;

    //HTTP User/Server Agent Strings
    private Map<String, AssetAttribute> httpUserAgents;
    private Map<String, AssetAttribute> httpServerAgents;


    //SSDP User/Server Agent
    private Map<String, AssetAttribute> ssdpUserAgents;
    private Map<String, AssetAttribute> ssdpServerAgents;

    //TLS fingerprints
    private Map<String, AssetAttribute> sslSignatures;

    // Client SSH Signatures
    private Map<String, AssetAttribute> clientSSH;

    // Server SSH Signatures
    private Map<String, AssetAttribute> serverSSH;

    //DHCP fingerprints
    private Map<String, AssetAttribute> dhcpReqOptionsSeq;
    private Map<String, AssetAttribute> dhcpReqOpt55Params;

    //Users
    private Map<String, AssetAttribute> krbsLastUser;

    //Domain Name
    private Map<String, AssetAttribute> domainnameDHCPResp;

    //Vendor Class
    private Map<String, AssetAttribute> vendorClassDHCPReq;

    //SYN ACK signatures
    private Map<String, AssetAttribute> ipTcpUdpSynAckSignatures;

    private List<String> types;

    private Data data;

    //Network Interfaces
    private Map<String, NetworkInterface> networkInterfaces;

    private Long discovered;

    private Long lastSeen;

    private Set<String> labels;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof AssetDiscovery)) {
            return false;
        }

        AssetDiscovery assetDiscovery = (AssetDiscovery) o;

        return (assetDiscovery.getLeAssetId().equals(leAssetId));
    }

    @Override
    public int hashCode() {
        return leAssetId.hashCode();
    }
}

