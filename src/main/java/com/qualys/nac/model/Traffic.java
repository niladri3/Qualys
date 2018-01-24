package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Traffic {

    private int port;

    private Long pktCount;

    private Long byteCount;

    private Long start;

    private Long end;
}
