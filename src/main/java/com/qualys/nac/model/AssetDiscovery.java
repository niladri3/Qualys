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

    private String lastLoggedOnUser;

    private String dnsName;

    private String netBiosName;

    private List<Port> openPorts;

    private List<Port> accessedPorts;

    private List<NetworkInterface> networkInterfaces;

    private List<Service> services;

    private List<Certificate> certificates;

    private List<AssetPortAttribute> sourcePorts;

    private List<AssetPortAttribute> destPorts;

    private AssetMacAttribute macOnWire;

    private AssetMacAttribute macInArpReq;

    private AssetMacAttribute macInDhcpResp;

    private AssetMacAttribute macInNetbiosResp;

    private AssetIntAttribute ttl;

    private AssetIntAttribute iniWinSize;

    private AssetIntAttribute synPktSize;

    private AssetIntAttribute sackOK;

    private AssetIntAttribute nop;

    private AssetIntAttribute df;

    private AssetIntAttribute tcpTimestamp;

    private AssetStringAttribute dhcpOptions;

    private AssetStringAttribute dhcpParam55;

    private AssetStringAttribute dhcpHostnameInReq;

    private AssetStringAttribute dhcpClientFqdn;

    private AssetStringAttribute dhcpVendorClass;

    private AssetStringAttribute dhcpRespOptions;

    private AssetStringAttribute dhcpSubnetMask;

    private AssetStringAttribute dhcpRouter;

    private AssetStringAttribute dhcpDomainname;

    private AssetStringAttribute dhcpPtrHostname;

    private AssetStringAttribute dhcpAHostname;

    private AssetStringAttribute nbnsHostname;

    private List<AssetStringAttribute> httpUserAgent;

    private AssetStringAttribute dhcpRelay;

    private AssetStringAttribute snmpSystemID;

    private Long discovered;

    private Long lastSeen;
}

