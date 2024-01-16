package com.qualys.nac.model;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.qualys.nac.model.asset.Pcap;
import com.qualys.nac.model.asset.SuggestedChanges;
import com.qualys.nac.model.asset.SystemValues;
import lombok.*;

@Builder
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Data
public class FeedbackPayload {

    private String customerUUID;
    private Long timestamp;
    private Boolean agrees;
    private Boolean isNew;
    private SystemValues systemValues;
    private SuggestedChanges suggestedChanges;
    private Pcap pcap;

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }
}
