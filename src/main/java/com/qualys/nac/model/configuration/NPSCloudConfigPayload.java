package com.qualys.nac.model.configuration;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.pnsconfiguration.Domain;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.util.Map;
import java.util.Set;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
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

    private Set<Domain> userProvidedDomains;

    private String customerUuid;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
