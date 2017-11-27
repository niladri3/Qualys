package com.qualys.nac.model.kafka;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscovery implements Serializable {
    private UUID customerUUID;
    private UUID leUUID;
    private String leAssetId;
    private String ip;
    private String mac;
    private long timestamp;
}

