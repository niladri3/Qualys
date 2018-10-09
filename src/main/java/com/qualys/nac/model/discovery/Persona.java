package com.qualys.nac.model.discovery;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Persona {
    private Router router;
    private DhcpServer dhcpServer;
    private DnsServer dnsServer;
    private AdServer adServer;

}
