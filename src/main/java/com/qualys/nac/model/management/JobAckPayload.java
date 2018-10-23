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
public class JobAckPayload {

    private UUID id;

    private String customerUuid;

    private String leId;

    private String activationCode;

    private Action action;

    private JobStatus status;

    private String module;

    private String message;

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