package com.qualys.nac.model.ics;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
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
    private EventType eventType;
    private String leAssetId;
    private String assetUuid;
    private Long lastSeen;
    private String protocol;
    private String operatingSystem;
    private String deviceBrandName;
    private String deviceModelName;
    private String deviceType;
    private LLDP lldp;
    private Profinet profinet;
    private S7 s7;
    private EthernetIP enip;


}
