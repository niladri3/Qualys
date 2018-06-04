package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerEvent {
    // Not supposed to be included in request body of PassiveScanner event message payload.
    private UUID id;
    private Long timestamp;
    private Severity severity;
    private String module;
    private String message;
    private PassiveScannerEventType type;
    private String data;
}
