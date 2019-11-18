package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.traffic.DNS;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;
import java.util.UUID;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PSAsset {

    private UUID id;
    private String address;
    private String hostname;
    private String macAddress;
    private String domainName;
    private Long discovered;
    private int port;
    private TCP tcp;
    private SSL ssl;
    private SYNACK synack;
    private HTTP http;
    private Map<String, DNS> dns;

}
