package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class VLan {

    @JsonProperty("ID")
    private String id;

    @JsonProperty("VLAN_ID")
    private String vLANId;

    @JsonProperty("IP_ADDRESS")
    private String ipAddress;

    @JsonProperty("NETMASK")
    private String netmask;

    @JsonProperty("NAME")
    private String name;
}
