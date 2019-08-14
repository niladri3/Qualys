package com.qualys.nac.model.sshparser;

import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
        return JSONUtil.convertToJson(this);
    }
}
