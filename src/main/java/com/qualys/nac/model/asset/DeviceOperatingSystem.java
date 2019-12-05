package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.Device;
import com.qualys.nac.model.discovery.OperatingSystem;
import com.qualys.nac.model.ics.EthernetIP;
import com.qualys.nac.model.ics.LLDP;
import com.qualys.nac.model.ics.Profinet;
import com.qualys.nac.model.ics.S7;
import com.qualys.nac.util.JSONUtil;
import lombok.*;

import java.util.Set;

/**
 * Output of Operating System and Device prediction.
 */
@Data
@Builder
@ToString
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class DeviceOperatingSystem {

    private String leId;
    private String leAssetId;
    private Long timestamp;
    private String macAddress;
    private String hostname;
    private String address;
    private OSPredictor predictor;

    /**
     * Operating System name and its corresponding attributes
     */
    private Set<OperatingSystem> probableOperatingSystems;

    /**
     * Device name and its corresponding attributes
     */
    private Set<Device> probableDevices;

    /**
     * Final Operating System
     */
    private OperatingSystem operatingSystem;

    /**
     * Final Device
     */
    private Device device;

    /**
     * Attributes of Operating System to be used by OT starts here.
     */
    private String osFamily;
    private String osMajor;
    private String osMinor;
    private String osPatch;
    private String osPatchMinor;
    /**
     * Attributes of Operating System to be used by OT ends here.
     */

    /**
     * New attributes including protocols required for OT starts here.
     */
    private String protocol;
    private LLDP lldp;
    private Profinet profinet;
    private S7 s7;
    private EthernetIP enip;

    /**
     * New attributes including protocols required for OT ends here.
     */

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
