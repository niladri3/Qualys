package com.qualys.nac.model.traffic20.otprotocol.srtp;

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
public class SRTPComponent {

    private String type;
    private Integer slotNo;
    private String uniqueIdentifier;
    private String firmwareVersion;
    private String firmwarePatch;
    private String bootVersion;
    private String bootPatch;
    private String relationship;

}
