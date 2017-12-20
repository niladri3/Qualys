package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetDiscoveryListPayload implements Serializable {
    private String leId;
    private List<AssetDiscovery> assetDiscoveryList;
}

