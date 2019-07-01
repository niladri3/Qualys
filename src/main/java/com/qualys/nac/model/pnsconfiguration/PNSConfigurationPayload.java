package com.qualys.nac.model.pnsconfiguration;

import com.qualys.nac.model.Action;
import com.qualys.nac.model.ConfigType;
import com.qualys.nac.model.Type;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class PNSConfigurationPayload {

    private Long timestamp;

    private UUID id;

    private Type type;

    private Action action;

    private ConfigType event;

    private AssetGroups assetGroups;

}
