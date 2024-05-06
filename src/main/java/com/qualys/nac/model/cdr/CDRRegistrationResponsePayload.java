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
    private String cloudType;
    private String accountId;
    private String region;
    private String podName;
    private String customerUuid;
    private String logFileUploadUrl;
    private PersonalizeResponse personalize;
    private IScanBindResponse iscan_bind;
    private String message;
}
