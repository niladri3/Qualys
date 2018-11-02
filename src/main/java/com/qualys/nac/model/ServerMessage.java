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
public class ServerMessage {


    private UUID id;

    private Action action;

    private Type type;

    private Long timestamp;

}
