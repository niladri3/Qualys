package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.*;
import com.qualys.nac.model.traffic20.CommonIndustrialProtocol;
import com.qualys.nac.model.traffic20.EtherCAT;
import com.qualys.nac.model.traffic20.Melsoft;
import com.qualys.nac.model.traffic20.DeltaV;
import lombok.*;
import lombok.Data;

import java.util.Map;
import java.util.Set;

/**
 * This data type is used to publish information such Asset Discovery, IPRleaase and OS/Device prediction details to ITAM, .
 */

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Asset {

    private EventType eventType;

    private String leId;

    private String assetUuid;

    private String customerUuid;

    private String address;

    private String macAddress;

    private String hostname;

    private String domainName;

    private String netbiosName;

    private Set<String> appProtocols;

    private Set<OperatingSystem> probableOperatingSystems;

    private OperatingSystem operatingSystem;

    private Device device;

    private Set<Device> probableDevices;

    private Map<String, NetworkInterface> networkInterfaces;

    private Set<String> gatewayIp;

    private Long firstSeen;

    private Long lastSeen;

    private Map<String, AssetAttribute> users;

    private Boolean isManaged;

    private Long assetFirstSeen;

    private Feedback feedback;

    private Set<String> labels;

    private Set<Long> tagIds;

    //private Set<String> ipAddresses;

    private Map<String, String> ipNetworkMap;

    private Boolean isInventoried;

    private Integer port;

    private OSPredictor predictor;

    //PSC-3504
    private String cookedUp;

    private String relationship;
    private String description;
    private String firmwareVersion;
    private String protocol;
    private String hardwareVersion;
    private String orderId;
    private String vendorName;
    private String vendorId;
    private String moduleType;
    private String moduleName;
    private String deviceCode;
    private Integer slotNo;
    private Integer rackNo;
    private String serialNumber;
    private String unitAddress;
    private String slaveAddress;

    private EthernetIP enip;
    private CommonIndustrialProtocol cip;
    private S7 s7;
    private Profinet pndcp;
    private Profinet pndcerpc;
    private Lldp lldp;
    private Bacnet bacnet;
    private ModBus modbus;
    private S7Plus s7plus;
    private DNP3 dnp3;
    private MMS mms;
    private AMS ams;
    private Fox fox;
    private PCCC pccc;
    private Fins fins;
    private EtherCAT ethercat;
    private Melsoft melsoft;
    private DeltaV deltaV;


    private String networkUuid;
}
