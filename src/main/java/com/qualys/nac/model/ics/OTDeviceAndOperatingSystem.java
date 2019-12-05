package com.qualys.nac.model.ics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OTDeviceAndOperatingSystem {
    private String customerUuid;
    private String leId;
    private String assetUuid;
    private Long lastSeen;
    private EventType eventType;
    private String protocol;

    private String osFamily;
    private String osMajor;
    private String osMinor;
    private String osPatch;
    private String osPatchMinor;

    private Device device;

    private LLDP lldp;
    private Profinet profinet;
    private S7 s7;
    private EthernetIP enip;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
