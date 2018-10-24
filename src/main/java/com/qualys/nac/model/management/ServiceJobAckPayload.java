package com.qualys.nac.model.management;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.Action;
import com.qualys.nac.model.Type;
import com.qualys.nac.util.SpringContextUtil;
import lombok.*;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ServiceJobAckPayload {

    @NonNull
    private UUID id;

    @NonNull
    private String customerUuid;

    @NonNull
    private String activationCode;

    @NonNull
    private Action action;

    @NonNull
    private JobStatus status;

    @NonNull
    private String module;

    @NonNull
    private String message;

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