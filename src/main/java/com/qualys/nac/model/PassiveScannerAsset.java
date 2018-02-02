package com.qualys.nac.model;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Data;

import java.util.List;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerAsset {

    private String leId;

    private String leAssetId;

    private Long assetId;

    private String assetUuid;

    private Long customerId;

    private String customerUuid;

    private String address;

    private String macAddress;

    private String dnsName;

    private String netBiosName;

    private OperatingSystem operatingSystem;

    private System system;

    private List<Port> openPorts;

    private List<Port> accessedPorts;

    private List<NetworkInterface> networkInterfaces;

    private List<Service> services;

    private List<Certificate> certificates;

    private Long firstSeen;

    private Long lastSeen;

}
