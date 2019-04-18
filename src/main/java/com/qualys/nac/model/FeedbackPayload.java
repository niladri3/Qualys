package com.qualys.nac.model;

import com.qualys.nac.model.asset.Pcap;
import com.qualys.nac.model.asset.SuggestedChange;
import com.qualys.nac.model.asset.SystemValues;
import lombok.*;

@Builder
@AllArgsConstructor
@ToString
@Data
public class FeedbackPayload {

    private String customerUuid;
    //required for assetService
    private String assetUuid;
    private Long timestamp;
    private Boolean agrees;
    private Boolean isNew;
    private SystemValues systemValues;
    private SuggestedChange suggestedChange;
    private Pcap pcap;
}
