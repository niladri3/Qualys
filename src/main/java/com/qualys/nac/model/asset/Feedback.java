package com.qualys.nac.model.asset;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Feedback {

    private boolean agrees;

    private Long submitted;

    private SystemValues systemValues;

    private SuggestedChange suggestedChange;

    private Pcap pcap;
}
