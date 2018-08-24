package com.qualys.nac.model.merge;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetDiscovery;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class AssetMergePayload {
    private String leId;

    private String customerUuid;

    private Long timestamp;

    private List<AssetMerge> assetMerges;
}