package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RegistrationPayload {

    private String source;

    // Customer UUID associated with the scanner.
    private String customerUuid;

    private String applianceId;

    private String applianceType;

    private String applianceUuid;

    // Details of the Passive Scanner.
    private Record record;

    private Capabilities capabilities;

    private List<IPV4Network> ipv4Network;

    private List<IPV6Network> ipv6Network;

    private List<Route> routes;

    private List<VLan> vlans;

    private ExtendedPlatform extendedPlatform;
}
