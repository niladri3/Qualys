package com.qualys.nac.model.cdr;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CDRRegistrationResponsePayload {

    private Integer status;
    private PersonalizeResponse personalize;
    private IScanBindResponse iscan_bind;
    private String message;
}
