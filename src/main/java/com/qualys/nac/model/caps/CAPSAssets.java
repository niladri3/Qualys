package com.qualys.nac.model.caps;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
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
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CAPSAssets {

    private String id;
    private String customerUuid;
    private String networkUuid;
    private String agentId;
    private String correlationID;
    private String traceRouteID;
    private String qMIP;
    private String hostname;
    private String domainName;
    private String binaryVersion;
    private Long timestamp;
    private Set<String> subnets;
    private List<CAPSAsset> assets;
    private AssetsEventType eventType;
    private List<String> dnsSuffixes;
}
