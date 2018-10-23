package com.qualys.nac.model.traffic;

import lombok.Data;

import java.util.Set;
@Data
public class SSL {
    private String serialNumber;
    private String issuer;
    private Set<String> serverNames;
    private Set<String> serverCommonNames;
    private Set<String> clientCommonNames;
    private Set<String> serverSanDnsNames;
    private Set<String> clientSanDnsNames;
}
