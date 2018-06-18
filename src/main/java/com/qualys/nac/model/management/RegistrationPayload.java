package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RegistrationPayload {

    private String source;

    // Customer UUID associated with the scanner.
    private String customerUuid;

    private String applianceId;

    private String applianceType;

    private String applianceUuid;

    // Details of the Passive Scanner.
    private Record record;

    private ExtendedPlatform extendedPlatform;
}
