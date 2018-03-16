package com.qualys.nac.model;

import lombok.Data;

import java.math.BigDecimal;
import java.util.List;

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

    private List<AssetStringAttribute> ipTcpUdpSignatures;

    //HTTP User/Server Agent Strings

    private List<AssetStringAttribute> httpUserAgents;

    private List<AssetStringAttribute> httpServerAgents;

    //TLS fingerprints

    private List<AssetStringAttribute> sslSignatures;

    //DHCP fingerprints

    private List<AssetStringAttribute> dhcpReqOptionsSeq;

    private AssetStringAttribute dhcpReqOpt55Params;

    //Source / Destination Ports

    private List<L4Port> sourcePorts;

    private List<L4Port> destPorts;

    //MAC Address

    private List<AssetStringAttribute> macAddressSrc;

    private List<AssetStringAttribute> macAddressDest;

    private AssetStringAttribute macAddressArpReq;

    private AssetStringAttribute macAddressDhcpResp;

    private AssetStringAttribute macAddressNetbiosResp;

    //Hostname

    private AssetStringAttribute hostnameDHCP;

    private AssetStringAttribute hostnameDHCPClientFQDN;

    private AssetStringAttribute hostnameNetbios;

    private List<AssetStringAttribute> hostnameDNSPtr;

    private List<AssetStringAttribute> hostnameDNSA;

    private List<AssetStringAttribute> krbsLastUser;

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

