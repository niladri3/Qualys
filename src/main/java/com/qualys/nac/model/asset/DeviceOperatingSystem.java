package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.model.traffic20.Type;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

import java.util.Set;

/**
 * Output of Operating System and Device prediction.
 * The json string of this is published to nac-asset-os-topic from nac-consolidation-service.
 * And nac-ot-os-device-topic from asset-service
 */
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeviceOperatingSystem {

    private String leId;
    private String leAssetId;
    private String assetUuid;
    private String customerUuid;
    private Long timestamp;
    private String macAddress;
    private String hostname;
    private String address;
    private OSPredictor predictor;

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
    * Attributes to be send to OTMS
     */

    @Builder.Default
    private EventType eventType = EventType.UPDATE;
    private String description;
    private String firmwareVersion;
    private Type protocol;
    private String hardwareVersion;
    private String orderId;
    private String vendorName;
    private String vendorId;
    private String moduleType;
    private String moduleName;
    private String deviceCode;
    private Integer slotNo;
    private Integer rackNo;
    private String operatingSystemName;
    private String deviceBrandName;
    private String deviceModelName;
    private String deviceType;
    //PSC-3504
    private String cookedUp;


    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
