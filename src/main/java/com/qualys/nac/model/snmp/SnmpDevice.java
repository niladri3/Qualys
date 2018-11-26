package com.qualys.nac.model.snmp;

import lombok.*;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class SnmpDevice {
    private String sysOID;
    private String vendor;
    private String model;
    private String capability;
    private String testingStatus;
    private String initialTku;
    private String kind;
    private String virtual;
}
