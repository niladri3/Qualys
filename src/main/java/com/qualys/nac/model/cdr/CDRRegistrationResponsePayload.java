package com.qualys.nac.model.cdr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CDRRegistrationResponsePayload {

    private Integer status;
    private PersonalizeResponse personalize;
    private IScanBindResponse iscan_bind;
    private String message;
}
