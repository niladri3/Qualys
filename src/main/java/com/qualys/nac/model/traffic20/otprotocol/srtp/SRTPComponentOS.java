package com.qualys.nac.model.traffic20.otprotocol.srtp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.asset.DeviceOperatingSystem;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import lombok.*;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SRTPComponentOS {

    private Long osTimestamp;
    private OperatingSystem os;
    private Set<OperatingSystem> probableOS;
    private Device device;
    private Set<Device> probableDevices;
    private String uniqueIdentifier;
    private Set<String> osProtocols;
    private Set<String> deviceProtocols;

    public static SRTPComponentOS formSRTPComponentDeviceOS(DeviceOperatingSystem deviceOperatingSystem) {

        if (null == deviceOperatingSystem || null == deviceOperatingSystem.getUniqueIdentifier() ||
                null == deviceOperatingSystem.getOperatingSystem()) {

            return null;

        }

        return SRTPComponentOS.builder()
                .uniqueIdentifier(deviceOperatingSystem.getUniqueIdentifier())
                .os(deviceOperatingSystem.getOperatingSystem())
                .probableOS(deviceOperatingSystem.getProbableOperatingSystems())
                .device(deviceOperatingSystem.getDevice())
                .probableDevices(deviceOperatingSystem.getProbableDevices())
                .osTimestamp(deviceOperatingSystem.getTimestamp())
                .osProtocols(deviceOperatingSystem.getOsProtocols())
                .deviceProtocols(deviceOperatingSystem.getDeviceProtocols())
                .build();
    }
}
