package com.qualys.nac.model.kafka;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;
import java.io.Serializable;
import java.util.Date;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscoveryPayload implements Serializable {
    private UUID customerUUID;
    private UUID leUUID;
    private Date timestamp;
    private String ip;
}

