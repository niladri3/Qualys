package com.qualys.nac.model.traffic;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
public class PassiveScannerTraffic {

    private String clientId;

    private String serverId;

    private String clientIp;

    private String serverIp;

    private Integer serverPort;

    private String protocol;

    private String serverApplication;

    private String serverName;

    private Long txBytes;

    private Long txPkts;

    private Long rxBytes;

    private Long rxPkts;

    private Long timestamp;

    @Override
    public boolean equals(Object o) {

        if (o == this) return true;
        if (!(o instanceof PassiveScannerTraffic)) {
            return false;
        }

        PassiveScannerTraffic passiveScannerTraffic = (PassiveScannerTraffic) o;

        return (passiveScannerTraffic.clientId.equals(clientId) &&
                passiveScannerTraffic.serverId.equals(serverId) &&
                passiveScannerTraffic.clientIp.equals(clientIp) &&
                passiveScannerTraffic.serverIp.equals(serverIp) &&
                passiveScannerTraffic.serverPort.equals(serverPort) &&
                passiveScannerTraffic.protocol.equals(protocol));
    }

    @Override
    public int hashCode() {
        return clientId.hashCode() +
                serverId.hashCode() +
                clientIp. hashCode() +
                serverIp.hashCode() +
                protocol.hashCode() +
                serverPort;
    }

}
