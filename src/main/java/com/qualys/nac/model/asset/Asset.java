package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EntityType;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.Source;
import com.qualys.nac.model.discovery.*;
import com.qualys.nac.model.management.network.Network;
import com.qualys.nac.model.traffic20.*;
import com.qualys.nac.model.traffic20.otprotocol.HoneywellCeentcomm;
import com.qualys.nac.model.traffic20.otprotocol.MetasysPrivateMessage;
import com.qualys.nac.model.traffic20.otprotocol.MicrosoftDiscoveryProtocol;
import com.qualys.nac.model.traffic20.otprotocol.Proconos;
import com.qualys.nac.model.traffic20.otprotocol.srtp.SRTP;
import com.qualys.nac.model.traffic20.protocol.CDP;
import lombok.Data;
import lombok.*;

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

    /**
     * eventType will be deprecated in the future release
     */
    private EventType eventType;

    /**
     * leId will be deprecated in the future release
     */
    private String leId;

    private String fileHash;

    private String assetUuid;

    /**
     * customerUuid will be deprecated in the future release
     */
    private String customerUuid;

    private String address;

    private String macAddress;

    private String hostname;

    private String hostnameSource;

    private String domainName;

    private String dnsSuffix;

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

    private String qcaCorrelationId;

    @JsonIgnore
    private boolean isDeleted;

    private Long assetFirstSeen;

    private Feedback feedback;

    private Set<String> labels;

    private Set<Long> tagIds;

    private Set<String> ipAddresses;

    private Boolean isInventoried;

    private Integer port;

    private OSPredictor predictor;

    //PSC-3504
    private String cookedUp;

    private String relationship;
    private String firmwareVersion;
    private String softwareVersion;
    private String hardwareVersion;
    private String protocol;
    private String orderId;
    private String vendorName;
    private String vendorId;
    private Integer slotNo;
    private Integer rackNo;
    private String fullRackPosition;
    private Long subSlotNo;
    private String serialNumber;
    private String unitAddress;
    private String slaveAddress;
    private String additionalModelInfo;
    private String uniqueIdentifier;
    private String firmwarePatch;
    private String bootVersion;
    private String bootPatch;
    private String componentKey;
    private EntityType entityType;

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
    private Crimson crimson;
    private CDP cdp;
    private Toyopuc toyopuc;
    private MicrosoftDiscoveryProtocol microsoftdiscoveryprotocol;
    private MetasysPrivateMessage metasysprivatemessage;
    private Proconos proconos;
    private HoneywellCeentcomm honeywellCeentcomm;
    private SRTP srtp;
    private Map<String, Object> otProtocol;
    private Browser browser;

    private Set<Network> networks;
    private String networkUuid;
    private Source source;
    private Set<Source> sources;
    private FileParsedAttr fileParsedAttrs;
    private String assetType;

    /**
     * External/public ips reported by appliance in below attributes
     */
    private Map<String, AssetAttribute> trackedExternalIps;

    @JsonIgnore
    public boolean isNonHostType() {
        return null != assetType && !"HOST".equalsIgnoreCase(assetType);
    }
}
