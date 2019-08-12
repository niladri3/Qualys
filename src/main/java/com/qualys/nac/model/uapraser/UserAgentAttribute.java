package com.qualys.nac.model.uapraser;

import com.qualys.nac.model.discovery.AssetAttribute;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.codehaus.jackson.map.ObjectMapper;

import java.io.IOException;
import java.util.Map;

/**
 * Used as an input for "nac-ua-parser-service" for parsing the given HTTP User agent strings.
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UserAgentAttribute {

    private String leId;
    private String leAssetId;
    private String macAddress;
    private String hostname;
    private String address;
    private Map<String, AssetAttribute> httpUserAgents;
    private Map<String, AssetAttribute> httpServerAgents;
    private Long timestamp;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (IOException e) {
            return null;
        }
    }
}
