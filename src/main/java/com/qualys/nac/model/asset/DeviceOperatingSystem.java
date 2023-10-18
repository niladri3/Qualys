package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EntityType;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.Source;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Output of Operating System and Device prediction.
 * The json string of this is published to nac-asset-os-topic from nac-consolidation-service.
 */
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeviceOperatingSystem {

    private Source source;
    private CloudAgentPassiveSensor caps;
    //TODO-- Implementation pending for below objects(nps and ipf)
    //private NetworkPassiveSensor nps;
    //private IndustrialProjectFile ipf;
    private String leId;
    private String leAssetId;
    private String assetUuid;
    private String customerUuid;
    private Long timestamp;
    private String macAddress;
    private String hostname;
    private String address;
    private OSPredictor predictor;
    private String fingerprint;
    /**
     * Used for fileParsedAssets
     */
    private String deviceUuid;
    private String fileHash;
    private Long subSlotNo;
    private String fullRackPosition;

    /**
     * Predictor used for detecting Operating System {@link OperatingSystem#getName()}
     */
    private Set<String> osProtocols;

    /**
     * Predictor used for detecting device({@link Device#getBrandName()}, {@link Device#getModelName()} and {@link Device#getType()}
     */
    private Set<String> deviceProtocols;

    /**
     * After confirming with ICS team if they ar caoable to consume multiple protocols then this will be implmented
     */
    //private Set<String> protocols;

    /**
     * Operating System name and its corresponding attributes
     */
    private Set<OperatingSystem> probableOperatingSystems;

    /**
     * Device name and its corresponding attributes
     */
    private Set<Device> probableDevices;

    /**
     * Final Operating System
     */
    private OperatingSystem operatingSystem;

    /**
     * Final Device
     */
    private Device device;

    /**
     * Confidence of the OS and Device
     */
    private Double confidence;

    /**
     * Attributes to be send to OTMS
     */

    @Builder.Default
    private EventType eventType = EventType.UPDATE;
    private String description;
    private String firmwareVersion;

    // Should be same as
    private String protocol;
    private String softwareVersion;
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
    private String relationship;
    private String unitAddress;
    private String slaveAddress;
    private String additionalModelInfo;
    private String uniqueIdentifier;
    private String firmwarePatch;
    private String bootVersion;
    private String bootPatch;
    private String componentKey;
    private EntityType entityType;
    private String macAddressFromSignature;
    private String hostnameFromSignature;
    //PSC-3504
    private String cookedUp;

    private Map<String, ComponentDeviceOS> componentDeviceOS;
    private Map<String, RackSlotDeviceOS> rackSlotDeviceOS;


    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
