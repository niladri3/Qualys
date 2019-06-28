package com.qualys.nac.model.configuration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AssetConfigurationPayload {

    private Long timestamp;

    private String customerUuid;

    private List<AssetConfiguration> assetConfigurations;

}
