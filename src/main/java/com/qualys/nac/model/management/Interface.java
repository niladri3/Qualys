package com.qualys.nac.model.management;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;

/**
 * Interface contract defined in init message
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Interface implements Serializable {

    private Boolean isActivated;
    private String linkState;
    private Integer speed;
    private Integer maxSpeed;
    private String duplex;
    private String ipAddress;
    private Mode mode;
}
