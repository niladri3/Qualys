package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import info.archinnov.achilles.annotations.*;
import lombok.Data;
import java.io.Serializable;
import java.util.List;

@Table(keyspace = "qualys_nac", table = "asset_discovery")
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscovery implements Serializable {
    @Column("le_id")
    @PartitionKey(value = 1)
    private String leId;

    @Column("customer_uuid")
    @PartitionKey(value = 2)
    private String customerUuid;

    @Column("le_asset_id")
    @ClusteringColumn
    private String leAssetId;

    @Column("customer_id")
    private Long customerId;

    @Column("asset_id")
    private Long assetId;

    @Column("asset_uuid")
    private String assetUuid;

    @Column("address")
    private String address;

    @Column("mac_address")
    private String macAddress;

    @Column("last_logged_user")
    private String lastLoggedOnUser;

    @Column("dns_host_name")
    private String dnsName;

    @Column("net_bios_name")
    private String netBiosName;

    @Column("operating_system")
    private String operatingSystem;

    @Column("open_ports")
    @EmptyCollectionIfNull
    private List<@JSON Port> openPorts;

    @Column("accessed_ports")
    @EmptyCollectionIfNull
    private List<@JSON Port> accessedPorts;

    @Column("network_interfaces")
    @EmptyCollectionIfNull
    private List<@JSON NetworkInterface> networkInterfaces;

    @Column("services")
    @EmptyCollectionIfNull
    private List<@JSON Service> services;

    @Column("certificates")
    @EmptyCollectionIfNull
    private List<@JSON Certificate> certificates;

    @Column("source_ports")
    @EmptyCollectionIfNull
    private List<@JSON AssetPortAttribute> sourcePorts;

    @Column("dest_ports")
    @EmptyCollectionIfNull
    private List<@JSON AssetPortAttribute> destPorts;

    @Column("system")
    @JSON
    private System system;

    @Column("mac_on_wire")
    @JSON
    private AssetMacAttribute macOnWire;

    @Column("mac_in_arp_req")
    @JSON
    private AssetMacAttribute macInArpReq;

    @Column("mac_in_dhcp_req")
    @JSON
    private AssetMacAttribute macInDhcpResp;

    @Column("mac_in_netbios_resp")
    @JSON
    private AssetMacAttribute macInNetbiosResp;

    @Column("ttl")
    @JSON
    private AssetIntAttribute ttl;

    @Column("ini_win_size")
    @JSON
    private AssetIntAttribute iniWinSize;

    @Column("syn_pkt_size")
    @JSON
    private AssetIntAttribute synPktSize;

    @Column("sack_ok")
    @JSON
    private AssetIntAttribute sackOK;

    @Column("nop")
    @JSON
    private AssetIntAttribute nop;

    @Column("df")
    @JSON
    private AssetIntAttribute df;

    @Column("tcp_timestamp")
    @JSON
    private AssetIntAttribute tcpTimestamp;

    @Column("dhcp_options")
    @JSON
    private AssetStringAttribute dhcpOptions;

    @Column("dhcp_param_55")
    @JSON
    private AssetStringAttribute dhcpParam55;

    @Column("dhcp_hostname_in_req")
    @JSON
    private AssetStringAttribute dhcpHostnameInReq;

    @Column("dhcp_client_fqdn")
    @JSON
    private AssetStringAttribute dhcpClientFqdn;

    @Column("dhcp_vendor_class")
    @JSON
    private AssetStringAttribute dhcpVendorClass;

    @Column("dhcp_resp_options")
    @JSON
    private AssetStringAttribute dhcpRespOptions;

    @Column("dhcp_subnet_mask")
    @JSON
    private AssetStringAttribute dhcpSubnetMask;

    @Column("dhcp_router")
    @JSON
    private AssetStringAttribute dhcpRouter;

    @Column("dhcp_domainname")
    @JSON
    private AssetStringAttribute dhcpDomainname;

    @Column("dhcp_ptr_hostname")
    @JSON
    private AssetStringAttribute dhcpPtrHostname;

    @Column("dhcp_a_hostname")
    @JSON
    private AssetStringAttribute dhcpAHostname;

    @Column("nbns_hostname")
    @JSON
    private AssetStringAttribute nbnsHostname;

    @Column("created")
    private Long created;

    @Column("updated")
    private Long updated;

    @Column("discovered")
    private Long discovered;

    @Override
    public String toString() {
        return "AssetDiscovery{" +
                "leId=" + leId + '\'' +
                ", leAssetId=" + leAssetId +
                '}';
    }
}

