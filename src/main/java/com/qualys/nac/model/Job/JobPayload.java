package com.qualys.nac.model.Job;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.Type;
import com.qualys.nac.util.SpringContextUtil;
import lombok.Data;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class JobPayload {

    private UUID id;

    private String leId;

    private String customerUuid;

    private Long timestamp;

    private Action action;

    private Type type;

    private String message;

    @Override
    public String toString(){
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch(JsonProcessingException jpe) {
            return null;
        }
    }
}
