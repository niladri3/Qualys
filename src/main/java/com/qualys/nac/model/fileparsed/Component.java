package com.qualys.nac.model.fileparsed;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.*;

import java.util.Map;

@NoArgsConstructor
@AllArgsConstructor
@ToString
@Builder
@Data
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
public class Component {
    private Integer slotNo;
    private Integer subSlotNo;
    private String uuid;
    private String moduleName;
    private String relationship;
    private Map<String, String> extensionAttrs;
    private String serialNumber;
    private String catalogNumber;
    private String manufacturer;
    private String majorRevision;
    private String minorRevision;
    private String firmwareRevision;
    private String firmwareVersion;
}
