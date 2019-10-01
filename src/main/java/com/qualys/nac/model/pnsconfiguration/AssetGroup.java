package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetGroup {

    private UUID id;

    private String assetUuid;

    private String name;

    private String env;

    private DetailType detailType;
    
    private List<String> details;

    private List<Long> tagIds;
}
