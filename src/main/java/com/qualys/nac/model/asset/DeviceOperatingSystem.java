package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.util.SpringContextUtil;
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

    @Override
    public String toString() {
        try {
            return SpringContextUtil.getObjectMapper().writeValueAsString(this);
        } catch (IOException e) {
            return null;
        }
    }
}
