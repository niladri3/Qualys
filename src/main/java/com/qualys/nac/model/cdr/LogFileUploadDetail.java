package com.qualys.nac.model.cdr;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class LogFileUploadDetail {

    private String url;
    private String secretKey;
    private String pathPrefix;
    private String authMethod;
    private String algo;
    private String fileName;
    private String fileType;
    private Long uploadIntervalInSec;

}
