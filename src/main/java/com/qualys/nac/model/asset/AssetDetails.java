package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.Source;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.NetworkInterface;
import com.qualys.nac.model.discovery.OperatingSystem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Set;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class AssetDetails {
    private String assetUuid;
    private String customerUuid;
    private Set<String> leIds;
    private String latestLeId;
    private Set<String> leAssetIds;
    private String address;
    private String macAddress;
    private String hostname;
    private Boolean isManaged;
    private Map<String, String> appProtocolHostname;
    private Map<String, NetworkInterface> networkInterfaces;
    private Map<String, Map<String, String>> managed;
    private Map<String, HostnameMacAddressDetails> unManaged;
    private Long assetFirstSeen;
    private Map<String, String> hostnameSourceMap;
    private Map<String, String> macSourceMap;
    private Long lastSeen;
    private OperatingSystem operatingSystem;
    private Device device;
    private Set<String> osProtocols;
    private Set<String> deviceProtocols;
    private Map<String, ComponentDeviceOS> componentDeviceOS;
    private String latestCapsLeaderId;
    private Set<String> capsAssetIds;
    private Source source;
}
