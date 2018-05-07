package com.qualys.nac.model.management;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
/**
 * Model Class for storing the calculated total pkt and byte data from pktInterfaces of PSAppliance health data.
 */
public class PacketInterface {
    long totalPktIn;
    long totalPktInError;
    long totalPktInDiscard;
    long totalPktOut;
    long totalPktOutError;
    long totalPktOutDiscard;
    long totalByteIn;
    long totalByteOut;
}
