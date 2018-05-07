package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerAssetPayload implements Serializable     {
    private String customerUuid;
    private String leId;
    private List<PassiveScannerAsset> passiveScannerAssets;
}
