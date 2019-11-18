package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonProperty;

public enum FlowType {

    @JsonProperty("http")
    HTTP,

    @JsonProperty("ssl")
    SSL,

    @JsonProperty("tcp")
    TCP,

    @JsonProperty("dns")
    DNS,

    @JsonProperty("ssh")
    SSH;

}
