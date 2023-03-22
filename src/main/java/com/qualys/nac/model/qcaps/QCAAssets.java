package com.qualys.nac.model.qcaps;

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
public class QCAAssets {

    private String id;
    private String customerUuid;
    private String networkUuid;
    private Long agentId;
    private String correlationId;
    private String hostname;
    private String assetUuid;
    private Long timestamp;
    private Set<String> subnets;
    private List<QCAAsset> assets;
    private AssetsEventType eventType;
}
