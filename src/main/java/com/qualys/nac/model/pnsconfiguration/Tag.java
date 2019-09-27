package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@Builder
public class Tag {
    private Boolean canBeSticky;
    private Long createdAt;
    private String defaultName;
    private Boolean deletable;
    private Boolean dynamicTagRuleExpires;
    private Boolean favorite;
    private String id;
    private Boolean inScope;
    private Boolean metaDataLocked;
    private String name;
    private Boolean removable;
    private Long tagId;
    private Long updatedAt;
}
