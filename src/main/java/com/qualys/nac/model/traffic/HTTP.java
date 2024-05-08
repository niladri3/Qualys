package com.qualys.nac.model.traffic;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HTTP {
    private String host;
    private String uri;
    private String clientUa;
    private String xforwardedFor;
}
