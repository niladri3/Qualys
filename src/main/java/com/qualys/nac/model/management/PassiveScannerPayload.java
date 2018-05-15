package com.qualys.nac.model.management;

import com.qualys.nac.model.management.Device;
import com.qualys.nac.model.management.Network;
import com.qualys.nac.model.management.NetworkProxy;
import com.qualys.nac.model.management.NetworkInterface;
import com.qualys.nac.model.management.ServiceHealth;
import com.qualys.nac.model.management.State;
import info.archinnov.achilles.annotations.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PassiveScannerPayload {
    /**
     * Customer UUID of the Passive Scanner.
     */
    private String customerUuid;

    /**
     * Passive Scanner Id.
     */
    private String leId;

    /**
     * Passive Scanner UUID
     */
    private String leUuid;

    /**
     * Timestamp of the registration of the Passive Scanner.
     */
    private Long registered;

    /**
     * Timestamp of the health data of the Passive Scanner.
     */
    private Long healthTimestamp;

    /**
     * Name of the Passive Scanner.
     */
    private String name;

    /**
     * Activation code of the Passive Scanner provided at the time of registration.
     */
    private Long activationCode;

    /**
     * States whether the AssetDiscovery cache of the Passive Scanner is reset or not.
     */
    private Boolean resetDiscoveryCache;

    /**
     * States whether the Traffic flow cache of the Passive Scanner is reset or not.
     */
    private Boolean resetTrafficCache;

    /**
     * Network details of the Passive Scanner.
     */
    private Network network;

    /**
     * Current network capacity of the Passive Scanner.
     */
    private Long networkCapacity;

    /**
     * Total network capacity of the Passive Scanner.
     */
    private Long totalNetworkCapacity;

    /**
     * Network proxy details of the Passive Scanner.
     */
    private NetworkProxy networkProxy;

    /**
     * Hardware details of the device including CPU, memory, disk, etc.
     */
    private Device device;

    /**
     * Serial number of the Passive Scanner.
     */
    private Long serialNumber;

    /**
     * Model number of the Passive Scanner.
     */
    private String modelNumber;

    /**
     * Location of the Passive Scanner.
     */
    private String location;

    /**
     * Deployment level of the Passive Scanner.
     */
    private String deploymentLevel;

    /**
     * Virtualization Platform of the Passive Scanner, applicable only if the
     * Scanner is of type 'Virtual'.
     */
    private String virtualizationPlatform;

    /**
     * Platform provider of the Passive Scanner.
     */
    private String platformProvider;

    /**
     * Current state of the Passive Scanner.
     */
    private State state;

    /**
     * Hostname of the Passive Scanner.
     */
    private String hostname;

    /**
     * States whether the Passive Scanner is enabled or not.
     */
    private Boolean isEnabled;

    /**
     * States whether the 'wLan' of the Passive Scanner is enabled or not.
     */
    private Boolean isWLanEnabled;

    /**
     * Current assetCount of the Passive Scanner.
     */
    protected Integer assetCount;

    /**
     * Current CPU usage of the Passive Scanner.
     */
    protected Float cpuUsage;

    /**
     * Current Memory usage of the Passive Scanner.
     */
    protected Float memoryUsage;

    /**
     * Current Disk usage of the Passive Scanner.
     */
    protected Float diskUsage;

    /**
     * Load Average of the Passive Scanner over 1 min.
     */
    protected Float loadAverageOverOneMin;

    /**
     * Load Average of the Passive Scanner over 5 mins.
     */
    protected Float loadAverageOverFiveMins;

    /**
     * Load Average of the Passive Scanner over 15 mins.
     */
    protected Float loadAverageOverFifteenMins;

    /**
     * Map of Management interfaces where key: ifName and value is {@link NetworkInterface}.
     */
    private Map<String, NetworkInterface> mgmtInterfaces;

    /**
     * Map of Packet interfaces where key: ifName and value is {@link NetworkInterface}.
     */
    private Map<String, NetworkInterface> pktInterfaces;

    /**
     * Map of services where key: serviceName and value is {@link ServiceHealth}.
     */
    private Map<String, ServiceHealth> services;

    /**
     * Total pktIn of all packet interfaces.
     */
    private Long pktIn;

    /**
     * Total pktInError of all packet interfaces.
     */
    private Long pktInError;

    /**
     * Total pktInDiscard of all packet interfaces.
     */
    private Long pktInDiscard;

    /**
     * Total pktOut of all packet interfaces.
     */
    private Long pktOut;

    /**
     * Total pktOutError of all packet interfaces.
     */
    private Long pktOutError;

    /**
     * Total pktOutDiscard of all packet interfaces.
     */
    private Long pktOutDiscard;

    /**
     * Total byteIn count of all packet interfaces.
     */
    private Long byteIn;

    /**
     * Total byteOut count of all packet interfaces.
     */
    private Long byteOut;
}
