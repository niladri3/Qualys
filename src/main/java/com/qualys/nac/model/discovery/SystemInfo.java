package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Builder
@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class SystemInfo {
    private Map<String, AssetAttribute> description;

    private Map<String, AssetAttribute> objectId;

    private Map<String, AssetAttribute> contactPersonName;

    /**
     * It's actually a hostname and should be removed from
     * systemInfo after Traffic v2.0
     */
    private Map<String, AssetAttribute> name;

    private Map<String, AssetAttribute> location;

    private Map<String, AssetAttribute> service;

    private Map<String, AssetAttribute> communityString;

    private Map<String, AssetAttribute> version;
}
