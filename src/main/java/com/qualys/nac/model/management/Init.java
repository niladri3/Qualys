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

    private Long activationCode;
    private Long registered;
    private Boolean resetDiscoveryCache;//Need to change to boolean
    private Boolean resetTrafficCache;//need to change to boolean
    private Network network;
    private NetworkProxy networkProxy;
    private Device device;
}
