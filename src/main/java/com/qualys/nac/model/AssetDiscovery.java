package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscovery {

    private String leId;

    private String leAssetId;

    private String address;

    private Boolean isDHCPRelay;

    private Boolean isDHCPServer;

    private Boolean isRouter;

    private Boolean isDNSServer;

    //TCP IP fingerprints

    private List<AssetStringAttribute> ipTcpUdpSignatures;

    //HTTP User/Server Agent Strings

    private List<AssetStringAttribute> httpUserAgents;

    private List<AssetStringAttribute> httpServerAgents;

    //TLS fingerprints

    private List<AssetStringAttribute> sslSignatures;

    //DHCP fingerprints

    private AssetStringAttribute dhcpReqOptionsSeq;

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

    private AssetStringAttribute hostnameDNSPtr;

    private AssetStringAttribute hostnameDNSA;

    private AssetStringAttribute krbsLastUser;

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

    private Long lastSeen;
}

