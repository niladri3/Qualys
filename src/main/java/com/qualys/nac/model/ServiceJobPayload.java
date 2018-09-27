package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.management.JobStatus;
import lombok.*;

import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ServiceJobPayload {

    @NonNull
    private String leId;

    @NonNull
    private String customerUuid;

    @NonNull
    private UUID id;

    @NonNull
    private String activationCode;

    @NonNull
    private Action action;

    //Field used at the time of ack
    private String module;

    //Field used at the time of ack
    private JobStatus status;

    @NonNull
    private Long timestamp;


}
