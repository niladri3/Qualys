package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.Map;
import java.util.Set;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SSL {

    private String subjectName;
    private Set<String> dnsNames;
    private Map<String, AssetAttribute> signatures;
    private String name;
    private String serialNumber;
    private String issuer;

}
