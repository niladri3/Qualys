package com.qualys.nac.model.migrate;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.merge.AssetMerge;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetMigratePayload {
    private String leId;

    private String customerUuid;

    private List<AssetMerge> assetMerges;
}