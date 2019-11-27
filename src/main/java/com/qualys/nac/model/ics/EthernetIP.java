package com.qualys.nac.model.ics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class EthernetIP {
    private String vendorId;
    private String itemRevision;
    private String hardwareVersion;
    private String productName;
    private Map<String, Set<String>> rack;
    private String productCode;
    private String serialNumber;
    private String deviceType;
}
