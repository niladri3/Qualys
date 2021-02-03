package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.asset.DeviceOperatingSystem;
import lombok.Data;
import lombok.*;
import org.apache.commons.lang3.StringUtils;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class FinsComponentOS {

    private Long osTimestamp;
    private Set<OperatingSystem> probableOS;
    private OperatingSystem os;
    private Device device;
    private Set<Device> probableDevices;
    private String unitAddress;
    private Set<String> osProtocols;
    private Set<String> deviceProtocols;

    public static FinsComponentOS formFinsComponentDeviceOS(DeviceOperatingSystem deviceOperatingSystem) {

        if (null == deviceOperatingSystem || StringUtils.isEmpty(deviceOperatingSystem.getUnitAddress()) ||
                (null == deviceOperatingSystem.getOperatingSystem() && null == deviceOperatingSystem.getDevice())) {

            return null;

        }

        return FinsComponentOS.builder()
                .unitAddress(deviceOperatingSystem.getUnitAddress())
                .device(deviceOperatingSystem.getDevice())
                .os(deviceOperatingSystem.getOperatingSystem())
                .probableOS(deviceOperatingSystem.getProbableOperatingSystems())
                .probableDevices(deviceOperatingSystem.getProbableDevices())
                .osTimestamp(deviceOperatingSystem.getTimestamp())
                .osProtocols(deviceOperatingSystem.getOsProtocols())
                .deviceProtocols(deviceOperatingSystem.getDeviceProtocols())
                .build();
    }
}