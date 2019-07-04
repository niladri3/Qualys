package com.qualys.nac.model.configuration;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssetConfiguration {

    private AssetGroupEventType eventType;

    private UUID uuid;

    private String name;

    private AssetGroupType assetGroupType;

    private String type;

    private Details details;

    private List<String> scanners;

    private String customerUuid;

}
