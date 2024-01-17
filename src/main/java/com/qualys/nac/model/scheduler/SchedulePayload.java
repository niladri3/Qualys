package com.qualys.nac.model.scheduler;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.*;

import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SchedulePayload {

    @NonNull
    private String triggerName;

    @NonNull
    private TriggerType triggerType;

    @NonNull
    private String triggerGroup;

    private String topic;

    private String topicKey;

    private String expression;

    private Long triggerTime;

    private String description;

    private String triggerMetadata1;

    private String triggerMetadata2;

    private String triggerMetadata3;

    private String triggerMetadata4;

    private String triggerMetadata5;

    @NonNull
    private Long timestamp;

    private Set<String> metadata;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
