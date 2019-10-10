package com.qualys.nac.model.scheduler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class TriggerMetadataPayload {

    public String triggerName;
    public String triggerGroup;
    public TriggerType triggerType;
    public String expression;
    public Long triggerTime;
    public String triggerMetadata1;
    public String triggerMetadata2;
    public String triggerMetadata3;
    public String triggerMetadata4;
    public String triggerMetadata5;
    public Long timestamp;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
