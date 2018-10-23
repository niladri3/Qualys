package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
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

    //INACTIVE is set when registration data comes in and saved in RegistrationPayload
    private State scannerState;

    //HashedApi password from registration data is converted to hashedApiPassword and save in RegistrationPayload
    private String apiPassword;


    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
