package com.qualys.nac.model.discovery;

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
public class Lldp {

    private Map<String, AssetAttribute> softwareVersion;

    private Map<String, AssetMacaddressAttribute> portId;

    private Map<String, AssetAttribute> capabilities;
}