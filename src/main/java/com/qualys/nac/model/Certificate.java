package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Certificate {

    private String format;

    private String fingerprint;

    private String parent;

    private String source;

    private String value;

}
