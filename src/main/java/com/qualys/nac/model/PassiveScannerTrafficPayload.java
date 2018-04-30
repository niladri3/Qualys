package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerTrafficPayload implements Serializable     {
    private UUID id;
    private List<PassiveScannerTraffic> passiveScannerTrafficFlows;
}
