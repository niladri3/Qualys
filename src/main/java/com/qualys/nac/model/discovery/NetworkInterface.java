package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NetworkInterface {
    private String address;
    private String macAddress;
    private Boolean seenByArp;
    private Boolean seenByDHCP;
    private Long timestamp;
    private List<String> gatewayIp;
}
