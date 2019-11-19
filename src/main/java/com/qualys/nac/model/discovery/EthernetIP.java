package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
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

    private Map<String, AssetAttribute> deviceType ;

    private Map<String, AssetAttribute> productName ;
}
