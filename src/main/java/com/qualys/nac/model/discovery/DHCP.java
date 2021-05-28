package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DHCP {
    private String hostname;
    private Long lease;
    private String subnetMask;
    private Set<String> dnsServer;
    //DHCP fingerprints
    private Map<String, AssetAttribute> dhcpReqOptionsSeq;
    private Map<String, AssetAttribute> dhcpReqOpt55Params;
    private Map<String, Map<String, String>> dhcpReqOpt124Params;
    private Map<String, Map<String, String>> dhcpReqOpt125Params;
    //Vendor Class
    private Map<String, AssetAttribute> vendorClassDHCPReq;
}
