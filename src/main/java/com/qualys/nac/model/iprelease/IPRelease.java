package com.qualys.nac.model.iprelease;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class IPRelease {
    private String address;
    private String leAssetId;
    private String reason;
}
