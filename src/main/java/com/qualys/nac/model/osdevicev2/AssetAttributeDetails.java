package com.qualys.nac.model.osdevicev2;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetAttributeDetails {

    private String softwareVersion;
    private String firmwareVersion;
    private String hardwareVersion;
    private String serialNumber;
    private String orderId;
    private String uuid;
    private String macAddress;
    private String hostname;
}
