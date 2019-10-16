package com.qualys.nac.model.scheduler;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.*;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TriggerMetadataPayload {

    @NonNull
    public String triggerName;

    @NonNull
    public String triggerGroup;

    @NonNull
    public TriggerType triggerType;

    public String expression;

    public Long triggerTime;

    public String triggerMetadata1;

    public String triggerMetadata2;

    public String triggerMetadata3;

    public String triggerMetadata4;

    public String triggerMetadata5;

    @NonNull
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
