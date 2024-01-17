package com.qualys.nac.model.cdr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CDRRegistrationPayload {

    private String scannerId;
    private String apiPassword;
    private String distributionServer;
    private String distributionLogin;
    private String distributionPassword;
    private String nocHostServer;
    private String jobdServer;
    private DeploymentState deploymentState;
    private String productUuid;
    private Boolean isConnected;

}
