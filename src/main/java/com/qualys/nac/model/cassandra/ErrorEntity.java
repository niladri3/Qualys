package com.qualys.nac.model.cassandra;

import lombok.Data;
import info.archinnov.achilles.annotations.*;

import java.util.Date;
import java.util.UUID;

@Table(table = "error")
@Data
public class ErrorEntity {
    @PartitionKey(value = 1)
    @Column("customer_id")
    private UUID customerUUID;

    @PartitionKey(value = 2)
    @Column("asset_id")
    private UUID leUUID;

    @Column("type")
    @ClusteringColumn(value = 1)
    private String type;

    @TimeUUID
    @ClusteringColumn(value = 2, asc = false)
    @Column("error_time_id")
    private UUID errorTimeUUID;

    @Column("error_time")
    private Date error_time;

    @Column("key")
    @JSON
    private String key;

    @Column("payload")
    @JSON
    private String payload;

    @Column("error_message")
    private String errorMessage;

    @Column("processed")
    private Boolean processed;

    @Override
    public String toString() {
        return "ErrorEntity{" +
                "customerUUId=" + customerUUID +
                ", leUUId=" + leUUID +
                ", type='" + type + '\'' +
                ", errorTimeUUId=" + errorTimeUUID +
                ", error_time=" + error_time +
                ", key='" + key + '\'' +
                ", payload='" + payload + '\'' +
                ", errorMessage='" + errorMessage + '\'' +
                ", processed=" + processed +
                '}';
    }
}
