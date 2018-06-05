package com.qualys.nac.model.command;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import lombok.*;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommandPayload {

    private UUID id;

    private String customerUuid;

    private String leId;

    private Command command;

    private Long timestamp;

    @Override
    public String toString(){
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch(JsonProcessingException jpe) {
            return null;
        }
    }
}
