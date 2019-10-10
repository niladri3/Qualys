package com.qualys.nac.model.scheduler;

import lombok.Data;
import lombok.NonNull;

@Data
public class SchedulePayload {

    @NonNull
    private String triggerName;

    @NonNull
    private TriggerType triggerType;

    @NonNull
    private String triggerGroup;

    @NonNull
    private String topic;

    @NonNull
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

}
