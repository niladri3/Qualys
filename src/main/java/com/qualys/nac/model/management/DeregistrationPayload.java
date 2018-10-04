package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.EventType;
import com.qualys.nac.util.SpringContextUtil;
import lombok.Data;

/**
 * Model class representing the attributes used for de-registration of Passive Scanner.
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeregistrationPayload {
    private String customerUuid;
    private String scannerId;
    private Long timestamp;
    private EventType eventType;
    private String activationCode;


    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
