package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.qualys.nac.model.LogLevel;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.util.SpringContextUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class GeneralSettings {

    private Boolean appDetection;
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

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
