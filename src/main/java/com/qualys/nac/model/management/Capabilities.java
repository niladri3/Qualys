package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Capabilities {
    @JsonProperty("vlans")
    private String vlans;

    @JsonProperty("static_routes")
    private String staticRoutes;

    @JsonProperty("static_ipv6")
    private String staticIPv6;

    @JsonProperty("ipv6_vlans")
    private String ipV6VLans;

    @JsonProperty("ipv6_routes")
    private String ipv6Routes;

    @JsonProperty("EC2_whitelisted")
    private String ec2WhiteListed;
}
