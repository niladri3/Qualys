package com.qualys.nac.model.traffic;

import lombok.Data;

import java.util.Set;

@Data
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
