package com.qualys.nac.model.uapraser;

import com.qualys.nac.model.discovery.AssetAttribute;
import lombok.*;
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
    private String customerUuid;
    private String leId;
    private String leAssetId;
    private Map<String, AssetAttribute> httpUserAgents;
    private Long timestamp;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
