package com.qualys.nac.model;

import lombok.Data;
import java.util.Set;

@Data
public class AssetDiscovery {

    private EventType eventType;

    private String leAssetId;

    private String address;

    //TCP IP fingerprints

    private Set<AssetStringAttribute> ipTcpUdpSignatures;

    //HTTP User/Server Agent Strings

    private Set<AssetStringAttribute> httpUserAgents;

    private Set<AssetStringAttribute> httpServerAgents;

    //TLS fingerprints

    private Set<AssetStringAttribute> sslSignatures;

    //DHCP fingerprints

    private Set<AssetStringAttribute> dhcpReqOptionsSeq;

    private AssetStringAttribute dhcpReqOpt55Params;

    //MAC Address

    private Set<AssetStringAttribute> macAddressSrc;

    private Set<AssetStringAttribute> macAddressDest;

    private AssetStringAttribute macAddressArpReq;

    private AssetStringAttribute macAddressDhcpResp;

    private AssetStringAttribute macAddressNetbiosResp;

    //Hostname

    private AssetStringAttribute hostnameDHCP;

    private AssetStringAttribute hostnameDHCPClientFQDN;

    private AssetStringAttribute hostnameNetbios;

    private Set<AssetStringAttribute> hostnameDNSPtr;

    private Set<AssetStringAttribute> hostnameDNSA;

    //Users

    private Set<AssetStringAttribute> krbsLastUser;

    //Domain Name

    private AssetStringAttribute domainnameDHCPResp;

    //Vendor Class

    private AssetStringAttribute vendorClassDHCPReq;

    private Long discovered;

    private Long lastSeen;
}

