package com.qualys.nac.model.traffic;

import lombok.Data;

import java.util.Set;

@Data
public class DHCP {
    private Set<String> router_list; //What is this set of?
    private Integer lease;
    private String serv_addr;
    private String host_name;
    private String time_server;
    private String name_server;
    private String domain_name;
    private Set<String> ntp_server; //What is this set of?
    private String cl_fqdn;
    private String relay_agent;
}
