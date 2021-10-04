package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Map;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Rack {
    private Integer rackNo;
    private Map<String, Slot> slots;
    private String name;
    private String catalogNumber;
    private String firmwareVersion;
    private String vendorName;
    private String deviceType;
    private FileExtension fileExtension;
    private String manufacturer;
}
