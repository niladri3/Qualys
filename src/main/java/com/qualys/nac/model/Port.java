package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Port {

    private int value;

    private String l4Proto;

    private int count;

    private Long packets;

    private Long bytes;

    private Long timestamp;

    private List<Port> destinationPorts;
}
