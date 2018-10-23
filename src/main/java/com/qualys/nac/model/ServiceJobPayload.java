package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.management.JobStatus;
import com.qualys.nac.model.management.State;
import com.qualys.nac.util.SpringContextUtil;
import lombok.*;

import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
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


    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }


}
