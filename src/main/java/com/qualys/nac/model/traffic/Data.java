package com.qualys.nac.model.traffic;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;

@lombok.Data
@AllArgsConstructor
@NoArgsConstructor
public class Data {
    private SSL ssl;
    private HTTP http;
    private DNS dns;
    private DHCP dhcp;
}
