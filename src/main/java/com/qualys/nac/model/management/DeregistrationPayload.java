package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.EventType;
import lombok.Data;

/**
 * Model class representing the attributes used for de-registration of Passive Scanner.
 */
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
public class DeregistrationPayload {
    private String customerUuid;
    private String scannerId;
    private Long timestamp;
    private EventType eventType;
    private String activationCode;
}
