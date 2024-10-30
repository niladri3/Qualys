package com.qualys.nac.model.configuration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.MsgType;
import lombok.*;

import java.util.Map;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NPSCloudConfigPayload {

    @NonNull
    private UUID id;

    @NonNull
    private String leId;

    @NonNull
    private Long timestamp;

    @NonNull
    private EventType eventType;

    @NonNull
    private Event event;

    private Map<String, Map<String, SourceAttributes>> learntDomains;

    private String customerUuid;

    private MsgType msgType;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
