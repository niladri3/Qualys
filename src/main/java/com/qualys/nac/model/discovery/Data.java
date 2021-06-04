package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.traffic20.protocol.CDP;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@lombok.Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Data {

    private Snmp snmp;

    private CDP cdp;

    private Lldp lldp;

    private Profinet pndcp;

    private S7 s7;

    private EthernetIP enip;

    private Bacnet bacnet;

    private ModBus modbus;

    private S7Plus s7plus;


}
