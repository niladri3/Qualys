package com.qualys.nac.model.scheduler;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ScheduleAckPayload {

    public String triggerName;
    public String triggerGroup;
    public Long triggerTime;
    public ScheduleStatus status;
    public String message;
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
