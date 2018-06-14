package com.qualys.nac.model.migrate;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.merge.AssetMerge;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetMigratePayload {
    private String customerUuid;

    private Long timestamp;

    private List<AssetMigrate> assetMigrates;
}