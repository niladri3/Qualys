package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class AssetGroups {

    private List<AssetGroup> internalInventoried;

    private List<AssetGroup> internalNonInventoried;

    private List<AssetGroup> external;

    private List<AssetGroup> internalExcluded;

    private List<AssetGroup> oldInternalInventoried;

    private List<AssetGroup> oldInternalNonInventoried;

}
