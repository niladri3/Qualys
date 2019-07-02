package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.Action;
import com.qualys.nac.model.ConfigType;
import com.qualys.nac.model.Type;
import com.qualys.nac.util.SpringContextUtil;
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
public class PNSConfigurationPayload {


    private UUID id;

    private Long timestamp;

    private Type type;

    private Action action;

    private ConfigType event;

    private AssetGroups assetGroups;

    private GeneralSettings general;

    private Map<String,Map<String,InterfaceDetails>> interfaces;

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
