package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.traffic20.enip.Rack;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class EthernetIP {

    private Map<String, AssetAttribute> vendorId;

    private Map<String, AssetAttribute> itemRevision;

    private Map<String, AssetAttribute> deviceType;

    private Map<String, AssetAttribute> productName;

    private Map<String, AssetAttribute> productCode;

    /**
     * Map of racks is used in Common Industrial Protocol (CIP).
     * Key of the Map is "rack<rack number>", for e.g. rack0
     */
    private Map<String, Rack> racks;

    private Map<String, AssetAttribute> serialNumber;

    private Map<String, AssetAttribute> hardwareVersion;

    private Map<String, AssetAttribute> status;

    private Map<String, AssetAttribute> deviceCurrentState;
}
