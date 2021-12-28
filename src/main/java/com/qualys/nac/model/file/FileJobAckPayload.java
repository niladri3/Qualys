package com.qualys.nac.model.file;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.fileparsed.Action;
import com.qualys.nac.model.management.JobStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.util.UUID;


@Data
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileJobAckPayload {

    @NonNull
    private UUID id;

    @NonNull
    private String customerUuid;

    @NonNull
    private String fileHash;

    @NonNull
    private Action action;

    @NonNull
    private JobStatus status;

    @NonNull
    private String module;


    private String message;

    @NonNull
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
