package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AssetGroup {

    private UUID id;

    private String assetUuid;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String name;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private String env;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private DetailType detailType;

    @JsonInclude(JsonInclude.Include.NON_NULL)
    private List<String> details;
}
