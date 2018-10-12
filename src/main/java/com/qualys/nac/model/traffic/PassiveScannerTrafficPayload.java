package com.qualys.nac.model.traffic;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class PassiveScannerTrafficPayload implements Serializable     {
    private String customerUuid;
    private String leId;
    private Long timestamp;
    private PassiveScannerTraffic passiveScannerTrafficFlow;

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
