package com.qualys.nac.model.traffic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DHCP {
    private Set<String> routers;
    private Long lease;
    private String serverAddress;
    private String hostName;
    private Set<String> nameServers;
    private String domainName;
    private Set<String> ntpServers;
    private String clFqdn;
    private String relayAgent;
}
