package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class Feedback {

    private boolean agrees;

    private boolean isNew;

    private Long timestamp;

    private SystemValues systemValues;

    private SuggestedChanges suggestedChanges;

    private Pcap pcap;
}
