package com.qualys.nac.model.traffic;

@lombok.Data
public class Data {
    private SSL ssl;
    private HTTP http;
    private DNS dns;
    private DHCP dhcp;
}
