package com.qualys.nac.model.cdr;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CDRRegistrationResponsePayload {

    private Integer status;
    private PersonalizeResponse personalizeResponse;
    private IScanBindResponse iScanBindResponse;
    private String message;
}
