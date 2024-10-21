package com.qualys.nac.model.osdevicev2;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Set;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class OSDeviceDetails {

    /**
     * Fingerprint attribute will be set when this object is getting used in asset discovery table.
     * Also when this object is getting used to detect os/device from snmp_oid, snmp_sysdescription, telnet_bannerdata, telnet_seldata.
     */
    private String fingerprint;
    private OperatingSystem operatingSystem;
    private Device device;

    /**
     * Remove probableOperatingSystem
     */
    private Set<OperatingSystem> probableOperatingSystem;

    /**
     * Remove probableDevice
     */
    private Set<Device> probableDevices;
    private AssetAttributeDetails assetAttributeDetails;


    /**
     * Added as part of UPNP Discovery and UPNP Discovery Response
     */
    private String userAgent;
    private String serverAgent;


    /**
     * It is used in the case of parsing httpreqcontent type and httprescontent type
     */
    private String contentType;

    /**
     * It is used in the case of parsing NetBios
     */
    private String os;
    private String platformType;
    private String kernelVersion;

    /**
     * Confidence level of each outcome
     */
    private Double confidence;


    private Long count;
    private Long timestamp;

    /**
     * Remove osTimestamp
     */
    private Long osTimestamp;


}
