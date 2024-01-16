package com.qualys.nac.model.file;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.management.JobStatus;
import com.qualys.nac.util.SpringContextUtil;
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
public class FileMetadataPayload {

    private String customerUuid;
    private String leId;
    private UUID jobId;
    //file id that will be created by the cloud
    private String name;
    private Integer part;
    private Integer totalParts;
    private String downloadUrl;
    private Long timestamp;
    private JobStatus pcapJobStatus;
    private String message;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
