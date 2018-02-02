package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class OperatingSystem {

    private String name;
    private Confidence confidence;
}
