package com.qualys.nac.model.traffic;

import lombok.Data;

import java.util.Set;
@Data
public class SSL {
    private String serverName;
    private String serialNumber;
    private String issuer;
    private String serverSubjectName;
    private String clientSubjectName;
    private Set<String> serverDnsNames;
    private Set<String> clientDnsNames;
}
