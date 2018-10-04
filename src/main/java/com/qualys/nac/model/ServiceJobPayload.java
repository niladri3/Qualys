package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.management.JobStatus;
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


    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }


}
