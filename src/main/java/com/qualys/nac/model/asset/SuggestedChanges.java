package com.qualys.nac.model.asset;


import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SuggestedChanges {

    private String operatingSystem;

    private String hardware;

    private String website;

    private String comments;
}
