package com.qualys.nac.model.traffic;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerTrafficPayload implements Serializable     {
    private String customerUuid;
    private String leId;
    private Long timestamp;
    private List<PassiveScannerTraffic> passiveScannerTrafficFlows;
}
