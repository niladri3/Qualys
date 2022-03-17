package com.qualys.nac.model.traffic20.link;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetLink {
    private String customerUuid;
    private String assetUuid;
    private String oldAssetUuid;
    private LinkReason linkReason;
    private String linkValue;
    private Boolean isManaged;
}
