package com.qualys.nac.model.caps.protocol;

import com.qualys.nac.model.discovery.AssetAttribute;

import java.util.Map;

/**
 * @author prokade
 */
public class NetBIOS {
    private String hostname;
    private String operatingSystem;
    private String platformType;
    private Map<String, AssetAttribute> osVersion;

}
