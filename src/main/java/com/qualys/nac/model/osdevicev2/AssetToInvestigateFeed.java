package com.qualys.nac.model.osdevicev2;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.OSPredictor;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetToInvestigateFeed {

    public String assetUuid;
    public String leId;
    public Boolean isUnmappedFingerprintsFound;
    public Long timestamp;
    private String customerUuid;
    private String agentUuid;
}
