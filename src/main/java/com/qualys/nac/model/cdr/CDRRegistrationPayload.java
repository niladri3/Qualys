package com.qualys.nac.model.cdr;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CDRRegistrationPayload {

    private String scannerId;
    private String apiPassword;
    private String noChost;
    private String distributionServer;
    private String distributionLogin;
    private String distributionPassword;
    private String productUuid;

}
