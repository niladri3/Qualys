package com.qualys.nac.model.sshparser;

import com.qualys.nac.model.discovery.AssetAttribute;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.codehaus.jackson.map.ObjectMapper;

import java.io.IOException;
import java.util.Map;

/**
 * Used as an input for parsing SSH Signatures.
 */
@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class SSHVersionAttribute {
    private String leId;
    private String leAssetId;
    private String macAddress;
    private String hostname;
    private String address;
    private Map<String, AssetAttribute> clientSSH;
    private Map<String, AssetAttribute> serverSSH;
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
