package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.management.State;
import com.qualys.nac.model.pnsconfiguration.AssetGroups;
import lombok.*;

import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ServiceJobPayload {

    @NonNull
    private UUID id;

    @NonNull
    private String customerUuid;

    @NonNull
    private String activationCode;

    //At the time when Action.Register comes in then it is only required to create the PassiveScannerRegistration table
    private String apiPassword;

    @NonNull
    private Action action;

    //At the time when Action.Register comes in then it is only required to create the PassiveScannerRegistration table
    private State scannerState;

    @NonNull
    private Long timestamp;

    private AssetGroups assetGroups;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }


}
