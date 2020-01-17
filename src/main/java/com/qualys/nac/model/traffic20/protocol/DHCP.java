package com.qualys.nac.model.traffic20.protocol;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DHCP {
    private Set<String> routers;
    private Long lease;
    // Address of DHCP Server
    private String dhcpServer;
    // DNS Name servers
    private Set<String> dnsServers;
    private String domainName;
    private Set<String> ntpServers;
    private String clFqdn;
    private String relayAgent;
    private String subnetMask;
}
