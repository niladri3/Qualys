package com.qualys.nac.model.snmp;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.discovery.SystemInfo;
import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
@JsonInclude(JsonInclude.Include.NON_NULL)
public class SnmpInfo {
    private SystemInfo systemInfo;
    private String customerUuid;
    private String leId;
}
