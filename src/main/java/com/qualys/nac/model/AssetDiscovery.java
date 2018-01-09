package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import info.archinnov.achilles.annotations.*;
import info.archinnov.achilles.annotations.Enumerated.*;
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

    @Column("le_asset_id")
    @ClusteringColumn
    private String leAssetId;

    @Column("name")
    private String name;

    @Column("address")
    private String address;

    @Column("macAddress")
    private String macAddress;

    @Column("created")
    private Long created;

    @Column("updated")
    private Long updated;

    @Column("discovered")
    private Long discovered;

    @Enumerated
    @Column("discovery_method")
    private DISCOVERY_METHOD discoveryMethod;

    @Enumerated
    @Column("asset_type")
    private ASSET_TYPE assetType;

    @Column("last_logged_on_user")
    private String lastLoggedOnUser;

    @Column("dns_name")
    private String dnsName;

    @Column("net_bios_name")
    private String netBiosName;

    @Column("operating_system")
    private String operatingSystem;

    @Column
    @EmptyCollectionIfNull
    private List<@Codec(NetworkInterfaceCodec.class) NetworkInterface> networkInterfaceList;

    @Override
    public String toString() {
        return "AssetDiscovery{" +
                "leId=" + leId + '\'' +
                ", leAssetId=" + leAssetId +
                ", address=" + address +
                ", macAddress=" + macAddress +
                ", createdOn=" + created +
                ", updatedOn=" + updated +
                ", discoveredOn=" + discovered +
                '}';
    }

    public enum DISCOVERY_METHOD {
        DISCOVERY_METHOD_UNKNOWN,
        QAGENT,
        DNSNAME,
        NETBIOS,
        IP,
        INSTANCE_ID
    }

    public enum ASSET_TYPE {
        ASSET_TYPE_UNKNOWN,
        HOST,
        SCANNER,
        WAS,
        WAF,
        LE
    }
}

