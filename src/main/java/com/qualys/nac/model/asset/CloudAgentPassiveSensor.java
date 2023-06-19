package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import lombok.*;

import java.util.Set;

@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CloudAgentPassiveSensor {

    private String customerUuid;
    private String assetId;
    private Long timestamp;
    private String macAddress;
    private String hostname;
    private String address;
    private OSPredictor predictor;
    private String protocol;
    /**
     * Predictor used for detecting Operating System {@link OperatingSystem#getName()}
     */
    private Set<String> osProtocols;

    /**
     * Predictor used for detecting device({@link Device#getBrandName()}, {@link Device#getModelName()} and {@link Device#getType()}
     */
    private Set<String> deviceProtocols;
    private OperatingSystem operatingSystem;
    private Device device;
    private String softwareVersion;
    private String hardwareVersion;
    private String orderId;
    private String macAddressFromSignature;
    private String hostnameFromSignature;

}
