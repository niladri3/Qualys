package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscoveryPayload {
    private String leId;

    private String customerUuid;

    private Long customerId;

    private List<AssetDiscovery> assetDiscoveries;
}

