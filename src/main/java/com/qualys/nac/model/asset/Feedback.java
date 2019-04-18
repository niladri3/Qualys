package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@Builder
public class Feedback {

    private boolean agrees;

    private boolean isNew;

    private Long submitted;

    private SystemValues systemValues;

    private SuggestedChange suggestedChange;

    private Pcap pcap;
}
