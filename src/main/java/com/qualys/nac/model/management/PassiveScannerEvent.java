package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerEvent {
    private Long id;
    private Long timestamp;
    private Severity severity;
    private String module;
    private String message;
    private PassiveScannerEventType type;
    private String data;
}
