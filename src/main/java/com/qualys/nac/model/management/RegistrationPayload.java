package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RegistrationPayload {

    private EventType eventType;

    // Customer UUID associated with the scanner.
    private String customerUuid;

    // Registration timestamp in Epoch millisec.
    private Long timestamp;

    private String location;

    /************************************************************
     *  Below variables are with respect to qweb29.INTERANET_SCANNER table.
     ************************************************************/
    //@JsonProperty("scanner_id")
    // leId.
    private String scannerId;

    // ENABLED/PENDING mapped to -> com.qualys.nac.model.PSApplianceEntity#isEnabled (Enable scanning right after registration/configuration?)
    private String status;

    // Hostname of the Scanner.
    private String hostname;

    // ipV4Address of the scanner.
    private String ipAddress;

    // Name of the Scanner.
    private String friendlyName;

    // Is WLAN enabled on Scanner.
    private Integer wlanEnabled;

    // Is proxy enabled on Scanner
    private Integer proxyEnabled;

    // Serial Number of the Scanner.
    private Long serialNumber;

    // Model name of the scanner
    private String model;

    // PersonalizationCode of the Scanner.
    private Long activationCode;

    // Virtualization Platform of the Scanner - only applicable for Virtual Scanner.
    private String scannerPlatform;

    // Platform provider of the scanner
    private String platformProvider;

    // Type of Appliance
    private Integer applianceType;

    // UUID of the scanner
    private String uuid;
}
