package com.qualys.nac.model.traffic;

import lombok.Data;

import java.util.Set;

@Data
public class HTTP {
    private Set<String> hosts;
    private Set<String> uris;
    private Set<String> clientUas;
}
