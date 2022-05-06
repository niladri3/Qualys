package com.qualys.nac.model.management;

import lombok.Data;

import java.io.Serializable;

/**
 * Interface contract defined in init message
 */

@Data
public class Interface implements Serializable {

    private Boolean isActivated;
    private String linkState;
    private Integer speed;
    private Integer maxSpeed;
    private String duplex;
    private String ipAddress;
    private Mode mode;
}
