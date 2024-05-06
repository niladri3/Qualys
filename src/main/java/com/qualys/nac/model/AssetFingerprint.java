package com.qualys.nac.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class AssetFingerprint {

    private String fingerprint;
    private Long count;
    private Long timestamp;
}
