package com.qualys.nac.model.websocket;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.io.Serializable;

@Data
@Builder
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ApplianceConnectionStatePayload implements Serializable {
    private String customerUuid;
    private String activationCode;
    private Boolean isConnected;
    private Long timestamp;
}
