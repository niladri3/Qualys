package com.qualys.nac.model;

import com.qualys.nac.model.management.JobStatus;
import lombok.*;

import java.util.UUID;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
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
    private Service service;

    //Field used at the time of ack
    private JobStatus status;

    @NonNull
    private Long timestamp;


}
