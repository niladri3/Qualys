package com.qualys.nac.model.cdr;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CDRRegistrationResponsePayload {

    private Integer status;
    private String cloudType;
    private String accountId;
    private String podName;
    private String customerUuid;
    private String logFileUploadUrl;
    private PersonalizeResponse personalize;
    private IScanBindResponse iscan_bind;
    private String message;
}
