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
    private String triggerName;

    @NonNull
    private String triggerGroup;

    @NonNull
    private TriggerType triggerType;

    private String triggerDescription;

    private String expression;

    private Long triggerTime;

    private String triggerMetadata1;

    private String triggerMetadata2;

    private String triggerMetadata3;

    private String triggerMetadata4;

    private String triggerMetadata5;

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
