package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

/**
 * General Setting contract between PS Cloud and Passive Sensor
 */
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeneralSettings {

    private Long assetInactivityTime;
    private Long assetReportingInterval;
    private Long trafficReportingInterval;
    private Long healthReportingInterval;
    private Long extendedCloudOutageTime;
    private GeneralLogLevel logLevel;
    private Boolean inactivityTracking;
    private Boolean trafficReporting;
    private Boolean isOTEnabled;
    private Long ipInactivityTime;
    private Boolean broLogging;
    private Boolean reportAutomaticPrivateIP = false;
    private Boolean reportAutomaticPrivateIPV6 = false;
    private Set<Integer> upnpDiscPorts;
    private List<InfoUrl> infoUrls;
    private Set<Long> longLivedFlowPorts;
    private Boolean macLearningFromEthernetHeader;
    private Boolean macLearningFromArpResponse;
    private Set<Domain> domains;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
