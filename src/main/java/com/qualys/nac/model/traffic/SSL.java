package com.qualys.nac.model.traffic;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SSL {
    private String serverName;
    private String serialNumber;
    private String issuer;
    private String serverSubjectName;
    private String clientSubjectName;
    private Set<String> serverDnsNames;
    private Set<String> clientDnsNames;
}
