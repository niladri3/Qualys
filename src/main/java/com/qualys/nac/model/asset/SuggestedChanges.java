package com.qualys.nac.model.asset;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@Builder
public class SuggestedChanges {

    private String operatingSystem;

    private String hardware;

    private Os os;

    private Hardware device;

    private String website;

    private String comments;
}
