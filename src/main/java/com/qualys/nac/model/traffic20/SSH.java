package com.qualys.nac.model.traffic20;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.AssetAttribute;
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
public class SSH {

    /**
     * For {@link PSAsset} of type server, following {@link Map} will be of SSH Server Versions and
     * for {@link PSAsset} of type client, it'll be of SSH Client Versions.
     */
    private Map<String, AssetAttribute> version;

    private Map<String,AssetAttribute> sshClient;

    private Map<String,AssetAttribute> sshServer;

}
