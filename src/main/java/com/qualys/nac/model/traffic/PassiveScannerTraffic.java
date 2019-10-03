package com.qualys.nac.model.traffic;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.Set;


@NoArgsConstructor
@AllArgsConstructor
@Builder
@lombok.Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerTraffic {

    private String leId;

    private Long timestamp;

    private String clientId;

    private String serverId;

    private String clientIp;

    private String serverIp;

    private Boolean clientIsInventoried;

    private Boolean serverIsInventoried;

    private Integer clientPort;

    private Integer serverPort;

    private String clientHostname;

    private String clientMacaddress;

    private String serverHostname;

    private String serverMacaddress;

    private Boolean clientIsMobile;

    private Boolean serverIsMobile;

    private String protocol;

    private Long txBytes;

    private Long txPkts;

    private Long rxBytes;

    private Long rxPkts;

    private String type;

    private Data data;

    private String serverApplication;

    private Set<String> clientLabels;

    private Set<String> serverLabels;

    private List<Long> clientTagIds;

    private List<Long> servertTagIds;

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
                passiveScannerTraffic.clientPort.equals(clientPort) &&
                passiveScannerTraffic.protocol.equals(protocol));
    }

    @Override
    public int hashCode() {
        return clientId.hashCode() +
                serverId.hashCode() +
                clientIp.hashCode() +
                serverIp.hashCode() +
                protocol.hashCode() +
                serverPort
                + clientPort;
    }

    @Override
    public String toString() {
        try {
            return new ObjectMapper().writeValueAsString(this);
        } catch (JsonProcessingException jpe) {
            return null;
        }
    }

}
