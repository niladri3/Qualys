package com.qualys.nac.model.traffic;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.util.SpringContextUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.io.Serializable;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@lombok.Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerTrafficPayload implements Serializable {

    String customerUuid;
    PassiveScannerTraffic passiveScannerTraffic;

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
