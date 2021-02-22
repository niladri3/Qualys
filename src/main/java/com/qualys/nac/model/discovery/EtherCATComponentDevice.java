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
public class EtherCATComponentDevice {

    private Long deviceTimestamp;
    private Device device;
    private Set<Device> probableDevices;
    private String slaveAddress;
    private Set<String> deviceProtocols;

    public static EtherCATComponentDevice formEtherCATComponentDevice(DeviceOperatingSystem deviceOperatingSystem) {

        if (null == deviceOperatingSystem || StringUtils.isEmpty(deviceOperatingSystem.getSlaveAddress()) ||
                null == deviceOperatingSystem.getDevice()) {

            return null;

        }

        return EtherCATComponentDevice.builder()
                .slaveAddress(deviceOperatingSystem.getSlaveAddress())
                .device(deviceOperatingSystem.getDevice())
                .probableDevices(deviceOperatingSystem.getProbableDevices())
                .deviceTimestamp(deviceOperatingSystem.getTimestamp())
                .deviceProtocols(deviceOperatingSystem.getDeviceProtocols())
                .build();
    }
}