package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Slot {

    private String slotNo;
    private String trueSlotNo;
    private String catalogNumber;
    private String majorRevision;
    private String minorRevision;
    private String UUID;
    private String moduleName;
    private String deviceType;
    private FileExtension fileExtension;

}
