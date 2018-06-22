package com.qualys.nac.model.Command;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import lombok.*;

import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class CommandPayload {

    private UUID id;

    private String leId;

    private String customerUuid;

    private Command command;

    private String status;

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
