package com.qualys.nac.model.traffic20.otprotocol.srtp;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.model.traffic20.otprotocol.Rack;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SRTP {

    private String hostname;
    private Map<String, AssetAttribute> vendorName;
    private Map<String, SRTPComponent> components;
    /**
     * Map of racks is used in SRTP.
     * Key of the Map is "rack<rack number>", for e.g. rack0
     */
    private Map<String, Rack> racks;

}
