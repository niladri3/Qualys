package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class EventMessagePayload {
    private String leId;

    // Not supposed to be included in request body of PassiveScanner event message payload.
    private String customerUuid;

    private Long timestamp;

    private List<Event> events;
}
