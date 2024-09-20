package com.qualys.nac.model.cdr;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;


/**
 * Management Service will publish data for any event per deployment
 */

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CDRDeploymentServerMessage {

    private Action action;
    private String leId;
    private Set<String> productUuids;
    private Long timestamp;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
