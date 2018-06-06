package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IPV6Network {
    @JsonProperty("LAN_IPV6_NETWORK")
    private String lanIPv6Network;

    @JsonProperty("LAN_IPV6_NETWORK_CONFIGURED")
    private String lanIPv6NetworkConfigured;

    @JsonProperty("LAN_IPV6_ADDRESS")
    private String lanIPv6Address;

    @JsonProperty("LAN_IPV6_ADDRESS_CONFIGURED")
    private String lanIPv6AddressConfigured;

    @JsonProperty("LAN_IPV6_GATEWAY")
    private String lanIPv6Gateway;

    @JsonProperty("LAN_IPV6_GATEWAY_CONFIGURED")
    private String lanIPv6GatewayConfigured;

    @JsonProperty("UPDATED_ON")
    private String updatedOn;

    @JsonProperty("CREATED_ON")
    private String createdOn;
}
