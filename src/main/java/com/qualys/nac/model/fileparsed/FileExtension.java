package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class FileExtension {
    private String parentModuleName;
    private String assetId;
    private String MPIAddress;
    private String localInAddress;
    private String localOutAddress;
}
