package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.Action;
import com.qualys.nac.model.ConfigType;
import com.qualys.nac.model.Type;
import com.qualys.nac.model.management.State;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PNSConfigurationPayload {

    private UUID id;

    private Long timestamp;

    private Type type;

    private Action action;

    private ConfigType event;

    @Builder.Default
    private Boolean isOnlyTagUpdated = false;

    private State previousScannerState;

    private State currentScannerState;

    private AssetGroups assetGroups;

    private GeneralSettings general;

    private Map<String, Map<String, InterfaceDetails>> cpuSockets;



    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
