package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.Source;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

import java.util.Set;
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ComponentDeviceOS {
    private Long timestamp;
    private OSPredictor predictor;
    /**
     * Used for fileParsedAssets
     */
    private Source source;
    private String deviceUuid;
    private String fileHash;
    private Integer subSlotNo;
    private String fullRackPosition;

    private Set<String> osProtocols;
    private Set<String> deviceProtocols;
    private Set<OperatingSystem> probableOperatingSystems;
    private Set<Device> probableDevices;
    private OperatingSystem operatingSystem;
    private Device device;

    private String firmwareVersion;
    private String protocol;
    private String orderId;
    private String vendorName;
    private String vendorId;
    private String moduleType;
    private String moduleName;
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

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
