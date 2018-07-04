package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Init {

    private String activationCode;
    private Long registered;
    private Boolean resetDiscoveryCache;
    private Boolean resetTrafficCache;
    private Integer assetCapacity;
    private String deploymentMode;
    private Network network;
    private NetworkProxy networkProxy;
    private Device device;
}
