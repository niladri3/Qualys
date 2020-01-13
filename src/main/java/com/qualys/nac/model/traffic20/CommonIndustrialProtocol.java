package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.traffic20.enip.Rack;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.util.Map;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class CommonIndustrialProtocol {
    /**
     * Map of racks is used in Common Industrial Protocol (CIP).
     * Key of the Map is "rack<rack number>", for e.g. rack0
     */
    private Map<String, Rack> racks;
}
