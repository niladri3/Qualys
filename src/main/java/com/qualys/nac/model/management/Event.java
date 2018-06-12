package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Event {

    private Float version;
    private Long timestamp;
    private Long id;
    private Severity severity;
    private Long type;
    private String name;
    private String module;
    private String ifName;
    private Boolean isStanding;
    private Boolean isClear;
    private Boolean isSecurity;
    private Boolean isAudit;
    private Boolean isConfig;
    private com.qualys.nac.model.management.Data Data;
}
