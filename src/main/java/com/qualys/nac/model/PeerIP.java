package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PeerIP {

    private String value;

    private int count;

    private Long packets;

    private Long bytes;

    private Double timestamp;

    private Long lastSeen;
}
