package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetPayload implements Serializable     {
    private String customerUuid;
    private String leId;
    private List<Asset> assets;
}
