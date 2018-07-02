package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Event {

    private Float ver;
    private Long timestamp;
    private String id;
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
    //As per the contact user field is not there but in-case if it is required
    private String user;
    private Map<String,String> data;
}
