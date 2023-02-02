package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EntityType;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

import java.util.Set;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class RackSlotDeviceOS {

    private Long timestamp;
    private OSPredictor predictor;
    /**
     * Used for fileParsedAssets
     */
    private String fullRackPosition;

    private Set<String> osProtocols;

    private Set<String> deviceProtocols;

    private Set<OperatingSystem> probableOperatingSystems;

    private Set<Device> probableDevices;

    private OperatingSystem operatingSystem;
    private Device device;

    private String softwareVersion;
    private String firmwareVersion;
    private String hardwareVersion;
    private String protocol;
    private String orderId;
    private String vendorName;
    private String vendorId;
    private Integer slotNo;
    private Integer rackNo;
    private String serialNumber;
    private String relationship;
    private String firmwarePatch;
    private String bootVersion;
    private String bootPatch;
    private EntityType entityType;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
