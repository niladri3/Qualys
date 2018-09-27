package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Builder
@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetLinkMessagePayload {

    private String assetUuid;

    private String customerUuid;

    private String leId;

    private String leAssetId;

    private String oldAssetUuid;

    private Boolean isManaged;

    private Long timestamp;

}
