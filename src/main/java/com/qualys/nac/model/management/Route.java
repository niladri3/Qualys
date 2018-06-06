package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Route {

    @JsonProperty("ID")
    private String id;

    @JsonProperty("TARGET")
    private String target;

    @JsonProperty("TARGET_MASK")
    private String targetMask;

    @JsonProperty("GATEWAY")
    private String gateway;

    @JsonProperty("NAME")
    private String name;
}
