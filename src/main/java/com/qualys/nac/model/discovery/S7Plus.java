package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.traffic20.S7PlusComponent;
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
public class S7Plus {

    private Map<String, AssetAttribute> vendorId;

    private Map<String, AssetAttribute> orderId;

    private Map<String, AssetAttribute> firmwareVersion;

    private Map<String, AssetAttribute> description;

    private Map<String, AssetAttribute> function;

    private Map<String, AssetAttribute> hardwareVersion;

    private Map<String, AssetAttribute> installationDate;

    private Map<String, AssetAttribute> location;

    private Map<String, AssetAttribute> serialNumber;

    private Map<String, S7PlusComponent> components;




}
