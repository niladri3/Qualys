package com.qualys.nac.model.asset;


import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class QualysCloudAgentDetails {

    private Integer majorVersion;
    private Integer minorVersion;
    private String uniqueCorrelationID;
}
