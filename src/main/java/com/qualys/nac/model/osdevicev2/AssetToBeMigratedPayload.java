package com.qualys.nac.model.osdevicev2.migrate;


import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetToBeMigratedPayload {

    private String assetUuid;
    private String assetToMigrateInto;
    private MigrateFrom migrateFrom;
    private String leId;
    private String leAssetId;
    private Long timestamp;
    private MigrateSource source;
    private Boolean predictOsDevice;
}
