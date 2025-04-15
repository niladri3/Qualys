package com.qualys.nac.model;

import lombok.*;

@Data
@ToString
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LeIdLeAssetIdLink {

    private String leId;

    private String leAssetId;

    private Long lastSeen;
}
