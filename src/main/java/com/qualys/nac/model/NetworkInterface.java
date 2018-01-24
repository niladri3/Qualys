package com.qualys.nac.model;


import com.fasterxml.jackson.annotation.JsonInclude;
import info.archinnov.achilles.type.codec.Codec;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class NetworkInterface {

    private String name;

    private String address;

    private String macAddress;

    private String gatewayAddress;

    private String subnetMask;

    private String dnsAddress;
}
