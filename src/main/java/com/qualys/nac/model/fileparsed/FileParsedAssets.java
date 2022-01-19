package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)

public class FileParsedAssets {
    private String customerUuid;
    private String cephFileName;
    private String cephBucketName;
    private File file;
    private EngineeringTool engineeringTool;
    private Map<String, Device> devices;
}
