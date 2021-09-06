package com.qualys.nac.model.traffic20.profinet;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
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
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProfinetRack {
    private Integer rackNo;
    /**
     * Key of Map is "slot<slotNo>", for e.g. slot0, slot1
     */
    private Map<String, ProfinetSlot> slots;
}
