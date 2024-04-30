package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class PassiveScannerHealth {
    private Float cpuUsage;

    private Float memoryUsage;

    private Float diskUsage;

    private Integer maxThroughput;

    private Integer assetCount;

    private Long timestamp;

    // CPU average load in 1 min, 5 mins and 15 mins.
    private List<Float> loadAverage;

    // Used to store the map of Management interfaces where key: ifName and value is NetworkInterface
    private Map<String, NetworkInterface> mgmtInterfaces;

    // Used to store the map of Packet interfaces where key: ifName and value is NetworkInterface
    private Map<String, NetworkInterface> pktInterfaces;

    private Map<String, ServiceHealth> services;
}
