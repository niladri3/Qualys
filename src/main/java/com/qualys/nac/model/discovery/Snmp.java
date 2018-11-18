package com.qualys.nac.model.discovery;

import com.fasterxml.jackson.annotation.JsonInclude;
import info.archinnov.achilles.annotations.JSON;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Snmp {
    private SystemInfo systemInfo;
}
