package com.qualys.nac.model.traffic20.link;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.Source;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetLink {
    private String assetUuid;
    private String oldAssetUuid;
    private String linkReason;
    private String linkValue;
    private Boolean isManaged;
    private Source source;
}
