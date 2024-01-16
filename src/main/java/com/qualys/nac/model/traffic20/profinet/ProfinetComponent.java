package com.qualys.nac.model.traffic20.profinet;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfinetComponent {

    private Integer slotNo;
    private String orderId;
    private String serialNumber;
    private String vendorId;
    private String hardwareVersion;
    private String firmwareVersion;
    private String location;
    private String function;
    private String installationDate;
    private String description;
    private String relationship;

}
