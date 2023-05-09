package com.qualys.nac.model.caps;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * @author prokade
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
public class CAPSAssets {

    private String id;
    private String customerUuid;
    private String networkUuid;
    private String agentId;
    private String correlationId;
    private String hostname;
    private String assetUuid;
    private Long timestamp;
    private Set<String> subnets;
    private List<CAPSAsset> assets;
    private AssetsEventType eventType;
}
