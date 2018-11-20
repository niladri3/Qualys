package com.qualys.nac.model.traffic;

import lombok.Data;

@Data
public class HTTP {
    private String host;
    private String uri;
    private String clientUa;
    private String xForwardedFor;
}
