package com.qualys.nac.model.management;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class HealthPayload {
    private String leId;

    // Not required in health message JSON.
    private String customerUuid;

    private Long timestamp;

    private PassiveScannerHealth health;
}
