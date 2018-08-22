package com.qualys.nac.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ServerAckMessage {

    private UUID id;

    private ServerAckStatus ackStatus;

    private Type type;

    private String message;

    private Long timestamp;

}
