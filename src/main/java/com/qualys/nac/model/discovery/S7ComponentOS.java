package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.asset.DeviceOperatingSystem;
import lombok.*;
import lombok.Data;

import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class S7ComponentOS {

    private Long osTimestamp;
    private Set<OperatingSystem> operatingSystem;
    private OperatingSystem os;
    private Device device;
    private Set<Device> probableDevices;
    private String orderId;

    public static S7ComponentOS formS7PlusComponentDeviceOS(DeviceOperatingSystem deviceOperatingSystem) {

        return S7ComponentOS.builder()
                .orderId(deviceOperatingSystem.getOrderId())
                .device(deviceOperatingSystem.getDevice())
                .os(deviceOperatingSystem.getOperatingSystem())
                .operatingSystem(deviceOperatingSystem.getProbableOperatingSystems())
                .probableDevices(deviceOperatingSystem.getProbableDevices())
                .osTimestamp(deviceOperatingSystem.getTimestamp())
                .build();
    }
}
