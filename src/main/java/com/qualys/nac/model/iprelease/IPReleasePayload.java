package com.qualys.nac.model.iprelease;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.io.IOException;
import java.util.List;
import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IPReleasePayload {

    private UUID id;

    private String customerUuid;

    @NonNull
    private List<IPRelease> ipReleases;

    @NonNull
    private Long timestamp;

    @Override
    public String toString(){
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (IOException e) {
            return null;
        }
    }
}
