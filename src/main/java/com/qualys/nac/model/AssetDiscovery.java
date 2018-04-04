package com.qualys.nac.model;

import lombok.Data;
import java.util.Set;

@Data
public class AssetDiscovery {

    private EventType eventType;

    private String leAssetId;

    private String address;

    private Boolean isDHCPRelay;

    private Boolean isDHCPServer;

    private Boolean isRouter;

    private Boolean isDNSServer;

    private Long rxPkts;

    private Long txPkts;

    private Long rxBytes;

    private Long txBytes;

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

    //Source / Destination Ports

    private Set<L4Port> sourcePorts;

    private Set<L4Port> destPorts;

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

    private Set<AssetStringAttribute> krbsLastUser;

    //Subnet Mask

    private AssetStringAttribute subnetMastDHCPResp;

    //Domain Name

    private AssetStringAttribute domainnameDHCPResp;

    //Vendor Class

    private AssetStringAttribute vendorClassDHCPReq;

    //Router DHCP Response
    private AssetStringAttribute routerDHCPResp;

    //DHCP Relay
    private AssetStringAttribute dhcpRelay;

    private Long discovered;

    private Long timestamp;

    private Long lastScantime;
}

