package com.qualys.nac.model.file;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.Type;
import com.qualys.nac.model.management.JobStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
public class TechSupportPayload {

    private String customerUuid;
    private String leId;
    private UUID id;
    private String downloadUrl;
    private JobStatus jobStatus;
    private String message;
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
