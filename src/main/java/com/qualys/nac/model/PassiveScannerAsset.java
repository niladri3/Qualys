package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerAsset {

    private String leId;

    private String leAssetId;

    private String assetId;

    private String customerId;

    private String address;

    private String dnsHostName;

    private String netBiosName;

    private String operatingSystem;

    private System system;

    private List<Port> openPorts;

    private List<Port> accessedPorts;

    private List<NetworkInterface> networkInterfaces;

    private List<Service> services;

    private List<Certificate> certificates;

    private List<Traffic> traffic;

}
