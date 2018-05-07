package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerInterface {
    private Integer ifIndex;

    private String linkState;

    private Integer speed;

    private String duplex;

    private Long pktIn;

    private Long pktInError;

    private Long pktInDiscard;

    private Long pktOut;

    private Long pktOutError;

    private Long pktOutDiscard;

    private Long bcastReceived;

    private Long bcastTransmitted;

    private Long mcastReceived;

    private Long mcastTransmitted;

    private Long byteIn;

    private Long byteOut;
}
