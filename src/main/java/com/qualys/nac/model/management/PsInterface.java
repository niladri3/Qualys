package com.qualys.nac.model.management;

import lombok.Data;

import java.io.Serializable;

@Data
public class PsInterface implements Serializable {

    private Boolean isActive;
    private String linkState;
    private Integer speed;
    private String duplex;
}
