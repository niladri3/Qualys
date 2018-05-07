package com.qualys.nac.model.traffic;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class TrafficFlow {

    private EventType eventType;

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
        if (!(o instanceof TrafficFlow)) {
            return false;
        }

        TrafficFlow trafficFlow = (TrafficFlow) o;

        return (trafficFlow.clientId.equals(clientId) &&
                trafficFlow.serverId.equals(serverId) &&
                trafficFlow.clientIp.equals(clientIp) &&
                trafficFlow.serverIp.equals(serverIp) &&
                trafficFlow.serverPort.equals(serverPort) &&
                trafficFlow.protocol.equals(protocol));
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

