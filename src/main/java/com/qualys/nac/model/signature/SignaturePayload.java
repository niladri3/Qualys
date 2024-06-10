package com.qualys.nac.model.signature;

import com.qualys.nac.model.AssetFingerprint;
import com.qualys.nac.model.OSPredictor;
import com.qualys.nac.model.discovery.AssetAttribute;
import com.qualys.nac.util.JSONUtil;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class SignaturePayload {

    private String leId;
    private String leAssetId;
    private String macAddress;
    private String hostname;
    private String address;
    private String protocol;
    private Integer port;
    private OSPredictor osDeviceHandler;
    private SignaturePath signaturePath;
    private Map<String, AssetAttribute> signatures;
    private Map<String, String> dhcp124OrDhcp125Signatures;
    private Map<String, AssetFingerprint> upnpDiscoverySignatures;
    private Long discovered;
    private Long lastSeen;
    private Long timestamp;
    private Boolean readPredictionFromCache;

    @Override
    public String toString() {
        return JSONUtil.convertToJson(this);
    }
}
