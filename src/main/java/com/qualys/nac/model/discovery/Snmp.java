package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Snmp {
    /**
     * name attributes in {@link SystemInfo#getName()} is actually hostname
     * and should be removed from systemInfo after Traffic v2.0
     */
    private String hostname;
    private SystemInfo systemInfo;
    private Map<String, AssetAttribute> enterpriseNumber;
}
