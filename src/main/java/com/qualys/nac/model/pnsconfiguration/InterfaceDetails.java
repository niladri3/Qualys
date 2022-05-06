package com.qualys.nac.model.pnsconfiguration;


import com.fasterxml.jackson.annotation.JsonInclude;
import com.qualys.nac.model.management.Mode;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Interface contract defined in passive network sensor configuration
 */

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class InterfaceDetails {

    private Boolean activate;
    private Integer throughput;
    private String ipAddress;
    private Mode mode;
}
