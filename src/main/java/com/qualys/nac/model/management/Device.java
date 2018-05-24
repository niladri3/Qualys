package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Device {

    private String type;
    private String model;
    private String version;
    private String platform;
    private String profile;
    private CPUInfo cpu;
    private Capacity memory;
    private Capacity disk;
}
