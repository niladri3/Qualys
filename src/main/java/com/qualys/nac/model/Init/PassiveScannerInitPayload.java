package com.qualys.nac.model.Init;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PassiveScannerInitPayload {

    private String leId;
    private Long timestamp;
    private String customerUuid;
    private Init init;

}
