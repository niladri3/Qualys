package com.qualys.nac.model.cdr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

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
    private List<LogFileUploadDetail> logFileUploadDetails;
    private PersonalizeResponse personalize;
    private IScanBindResponse iscan_bind;
    private String message;
}
