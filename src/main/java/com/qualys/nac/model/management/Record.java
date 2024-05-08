package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Record {
    @JsonProperty("ID")
    private String id;

    @JsonProperty("SCANNER_ID")
    private String scannerId;

    @JsonProperty("TOKEN")
    private String token;

    @JsonProperty("USERNAME")
    private String userName;

    // ENABLED/PENDING mapped to -> com.qualys.nac.model.PassiveScannerEntity#isEnabled (Enable scanning right after registration
    @JsonProperty("STATUS")
    private String status;

    @JsonProperty("ML_VERSION")
    private String mlVersion;

    // Hostname of the Scanner.
    @JsonProperty("HOSTNAME")
    private String hostname;

    // ipV4Address of the scanner.
    @JsonProperty("IP_ADDRESS")
    private String ipAddress;

    @JsonProperty("ORCHESTRATOR")
    private String orchestrator;

    @JsonProperty("DIST_SERVER")
    private String distServer;

    @JsonProperty("AU_LOGIN")
    private String auLogin;

    @JsonProperty("AU_PASSWORD")
    private String auPassword;

    // Name of the Scanner.
    @JsonProperty("FRIENDLY_NAME")
    private String friendlyName;

    @JsonProperty("POLLING_INTERVAL")
    private String pollingInterval;

    @JsonProperty("ML_VERSION_LIST")
    private String mlVersionList;

    @JsonProperty("VULNSIGS_VERSION")
    private String vulnSigsVersion;

    @JsonProperty("ORCH_GROUP_ID")
    private String orchGroupId;

    @JsonProperty("SYSRPM_VERSION_LIST")
    private String sysRPMVersionList;

    @JsonProperty("POS")
    private String pos;

    @JsonProperty("AU_CRON_HOUR")
    private String auCronHour;

    @JsonProperty("AU_CRON_MINUTE")
    private String auCronMinute;

    @JsonProperty("NOCHOST_SERVER")
    private String nocHostServer;

    @JsonProperty("AU_LAST_CONNECT")
    private String auLastConnect;

    @JsonProperty("COMMENTS")
    private String comments;

    @JsonProperty("AU_LAST_MANUAL_UPDATE_REQ")
    private String auLastManualUpdateReq;

    // Is WLAN enabled on Scanner.
    @JsonProperty("WLAN_ENABLED")
    private String wlanEnabled;

    // Is proxy enabled on Scanner
    @JsonProperty("PROXY_ENABLED")
    private String proxyEnabled;

    @JsonProperty("INTEGRITY_LAST_CHECK")
    private String integrityLastCheck;

    @JsonProperty("INTEGRITY_CHECK")
    private String integityCheck;

    @JsonProperty("FRIENDLY_REBIND")
    private String friendlyRebind;

    @JsonProperty("DISTRO_VERSION")
    private String distroVersion;

    // Serial Number of the Scanner.
    @JsonProperty("SERIAL_NUMBER")
    private String serialNumber;

    @JsonProperty("MANUFACTURING_DAY")
    private String manufacturingDay;

    // Model name of the scanner
    @JsonProperty("MODEL")
    private String model;

    @JsonProperty("CAPACITY")
    private String capacity;

    @JsonProperty("NAC_ENABLED")
    private String nacEnabled;

    @JsonProperty("NAM_ENABLED")
    private String namEnabled;

    @JsonProperty("DEFAULT_NAC_PROFILE")
    private String defaultNACProfile;

    @JsonProperty("DEFAULT_NAM_PROFILE")
    private String defaultNAMProfile;

    @JsonProperty("PROFILE_LATEST_MAJOR")
    private String profileLatestMajor;

    @JsonProperty("PROFILE_LATEST_MINOR")
    private String profileLatestMinor;

    @JsonProperty("PROFILE_INSTALLED_MAJOR")
    private String profileInstalledMajor;

    @JsonProperty("PROFILE_INSTALLED_MINOR")
    private String profileInstalledMinor;

    @JsonProperty("LAST_NOTIFICATION")
    private String lastNotification;

    @JsonProperty("NOTIFICATION_FREQ")
    private String notificationFreq;

    @JsonProperty("VLANS_LATEST_MAJOR")
    private String vLANSLatestMajor;

    @JsonProperty("VLANS_INSTALLED_MAJOR")
    private String vLANSInstalledMajor;

    @JsonProperty("ROUTES_LATEST_MAJOR")
    private String routesLatestMajor;

    @JsonProperty("ROUTES_INSTALLED_MAJOR")
    private String routesInstalledMajor;

    // PersonalizationCode of the Scanner.
    @JsonProperty("ACTIVATION_CODE")
    private String activationCode;

    @JsonProperty("API_PASSWORD")
    private String apiPassword;

    @JsonProperty("USE_NEW_AUTH")
    private String useNewAuth;

    @JsonProperty("FDCC_ENABLED")
    private String fdccEnabled;

    @JsonProperty("IPV6_ADDRESS")
    private String ipV6Address;

    @JsonProperty("IPV6_NETWORK")
    private String ipV6Network;

    @JsonProperty("JOBD_SA_STATUS")
    private String jobdSAStatus;

    @JsonProperty("SCAND_VERSION")
    private String scandVersion;

    @JsonProperty("LAST_JOBD_POLLED_DATE")
    private String lastJobdPolledDate;

    @JsonProperty("LAST_POLLED_DATE")
    private String lastPolledDate;

    @JsonProperty("SCANNER_PLATFORM")
    private String scannerPlatform;

    @JsonProperty("TOTAL_CAPACITY")
    private String totalCapacity;

    @JsonProperty("SLICES_RUNNING")
    private String slicesRunning;

    // Platform provider of the scanner
    @JsonProperty("PLATFORM_PROVIDER")
    private String platformProvider;

    @JsonProperty("IPV6_ADDRESS_STATIC")
    private String ipV6AddressStatic;

    @JsonProperty("IPV6_ENABLED")
    private String ipV6Enabled;

    @JsonProperty("NETWORK_ID")
    private String networkId;

    // Type of Passive Scanner.
    @JsonProperty("APPLIANCE_TYPE")
    private String applianceType;

    // UUID of the scanner
    @JsonProperty("UUID")
    private String uuid;

    @JsonProperty("CMD_ONLY_START")
    private String cmdOnlyStart;

    @JsonProperty("PROXY_EC2_ENABLED")
    private String proxyEC2Enabled;

    @JsonProperty("LAST_OFFLINE_SYNC_DATE")
    private String lastOfflineSyncDate;
}
