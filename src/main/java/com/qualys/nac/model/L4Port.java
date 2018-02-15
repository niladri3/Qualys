package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class L4Port {

    private int value;

    private String protocol;

    private int count;

    private Long packets;

    private Long bytes;

    private Long timestamp;

    private List<L4Port> destinationPorts;
}
