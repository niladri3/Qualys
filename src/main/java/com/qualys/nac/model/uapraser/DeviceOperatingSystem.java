package com.qualys.nac.model.uapraser;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Set;

/**
 * Output of "nac-ua-parser-service" after parsing the given HTTP User agent strings.
 */
@Data
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeviceOperatingSystem {

    private String customerUuid;
    private String leId;
    private String leAssetId;
    private Long timestamp;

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
}
