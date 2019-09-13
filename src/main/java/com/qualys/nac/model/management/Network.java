package com.qualys.nac.model.management;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.Map;
import java.util.Set;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Network {

    private String macAddress;
    private String address;
    private String netmask;
    private String nextHop;
    private Set<String> domainServers;
    private Integer mgmtInterfaces;
    private PacketInterfaces pktInterfaces;
    private Map<String,Map<String,Interface>> cpuSockets;
    private IPV6 ipv6;
    private String bootProto;
    private String dnsDomain;

}
