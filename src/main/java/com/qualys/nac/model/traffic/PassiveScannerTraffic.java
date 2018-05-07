package com.qualys.nac.model.traffic;

import com.qualys.nac.model.EventType;
import lombok.*;

import java.util.Map;
import java.util.Set;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
public class PassiveScannerTraffic {

    private EventType eventType;

    private String customerUuid;

    private String leId;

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

}
