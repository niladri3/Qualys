package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

import java.io.IOException;
import java.util.Set;

/**
 * Output of "nac-ua-parser-service" after parsing the given HTTP User agent strings.
 */
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeviceOperatingSystem {

    private String leId;
    private String leAssetId;
    private Long timestamp;
    private String macAddress;
    private String hostname;
    private String address;
    private OSPredictor predictor;

    /**
     * Operating System name and its corresponding attributes from User Agent string
     */
    private Set<OperatingSystem> probableOperatingSystems;

    /**
     * Device name and its corresponding attributes from User Agent string.
     */
    private Set<Device> probableDevices;

    /**
     * Final Operating System chosen from the parsing of HTTP User Agent strings.
     */
    private OperatingSystem operatingSystem;

    /**
     * Final Device chosen from the parsing of HTTP User Agent Strings.
     */
    private Device device;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
