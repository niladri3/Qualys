package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.management.network.Network;
import lombok.*;
import lombok.Data;

import java.io.Serializable;
import java.util.List;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class NetworkInterface implements Serializable {
    private String address;
    private String macAddress;
    private Boolean seenByArp;
    private Boolean seenByDHCP;
    private Long timestamp;
    private List<String> gatewayIp;
    private Set<String> dnsServers;
    private Network network;
    private String subnetMask;
}
