package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import info.archinnov.achilles.annotations.ClusteringColumn;
import info.archinnov.achilles.annotations.Column;
import info.archinnov.achilles.annotations.PartitionKey;
import info.archinnov.achilles.annotations.Table;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@Table(keyspace = "qualys_nac", table = "asset_discovery")
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscovery implements Serializable {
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
}

