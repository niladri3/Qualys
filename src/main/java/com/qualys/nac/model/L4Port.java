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

    private Double timestamp;

    private Long rxPkts;

    private Long txPkts;

    private Long rxBytes;

    private Long txBytes;

    private List<PeerIP> peerIp;
}
