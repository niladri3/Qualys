package com.qualys.nac.model.cassandra;

import com.qualys.nac.model.kafka.AssetDiscovery;
import info.archinnov.achilles.annotations.*;
import lombok.Data;

import java.util.Date;
import java.util.UUID;

@Table(keyspace = "qualys_nac", table = "asset_discovery")
@Data
public class AssetDiscoveryEntity {

    @Column("customer_uuid")
    @PartitionKey(value = 1)
    private UUID customerUUID;

    @Column("le_uuid")
    @PartitionKey(value = 2)
    private UUID leUUID;

    @Column("le_asset_id")
    @ClusteringColumn
    private String leAssetId;

    @Column("mac")
    private String mac;


    @Column("ip")
    private String ip;


    @Column("created")
    private Date createdOn;

    @Column("updated")
    private Date updatedOn;

    @Column("discovered")
    private Date discoveredOn;

    @Override
    public String toString() {
        return "AssetDiscoveryEntity{" +
                "customerUUId=" + customerUUID +
                ", leUUID='" + leUUID + '\'' +
                ", leAssetId=" + leAssetId +
                ", ip=" + ip +
                ", mac=" + mac +
                ", createdOn=" + createdOn +
                ", updatedOn=" + updatedOn +
                ", discoveredOn=" + discoveredOn +
                '}';
    }

    public static AssetDiscoveryEntity fromAssetDiscovery (AssetDiscovery assetDiscovery) {
        if (assetDiscovery != null) {
            AssetDiscoveryEntity assetDiscoveryEntity = new AssetDiscoveryEntity();
            assetDiscoveryEntity.setCustomerUUID(assetDiscovery.getCustomerUUID());
            assetDiscoveryEntity.setLeUUID(assetDiscovery.getLeUUID());
            Date currDate = new Date();
            assetDiscoveryEntity.setCreatedOn(currDate);
            assetDiscoveryEntity.setUpdatedOn(currDate);
            assetDiscoveryEntity.setDiscoveredOn(new Date(assetDiscovery.getTimestamp()));
            assetDiscoveryEntity.setIp(assetDiscovery.getIp());
            assetDiscoveryEntity.setMac(assetDiscovery.getMac());
            assetDiscoveryEntity.setLeAssetId(assetDiscovery.getLeAssetId());
            return assetDiscoveryEntity;
        }
        return null;
    }
}
