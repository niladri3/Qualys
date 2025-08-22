package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IoTDeviceOS {

    private String leId;

    private String leAssetId;

    private String address;

    private String macAddress;

    private String hostname;

    private Long discovered;

    private Long lastSeen;

    private String operatingSystem;

    private String deviceType;

    private String friendlyName;

    private String manufacturer;

    private String manufacturerURL;

    private String modelDescription;

    private String modelName;

    private String modelNumber;

    private String modelURL;

    private String serialNumber;

    private String uuid;

    private String firmwareVersion;

    private String hardwareVersion;

    private String softwareVersion;

    private String iotDeviceMacAddress;

    private String iotDeviceHostName;

    private Map<String, IotServiceDetails> serviceList;

    private QualysCloudAgentDetails qualysCloudAgentDetails;

}
