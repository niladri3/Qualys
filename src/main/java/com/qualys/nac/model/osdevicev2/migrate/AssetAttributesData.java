package com.qualys.nac.model.osdevicev2.migrate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.util.CollectionUtils;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * @author prokade
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AssetAttributesData {
    Map<String, Map<String, String>> otProtocolAttributes = new HashMap<>();
    Map<String, Set<Integer>> rackSlotInfo = new HashMap<>();
    Map<String, Integer> rackSlotParent = new HashMap<>();
    Map<String, Map<String, String>> componentsAttributes = new HashMap<>();
    Map<String, Map<String, String>> rackSlotAttributes = new HashMap<>();
    Set<String> appProtocols = new HashSet<>();

    public boolean isMigrationRequired() {
        return !CollectionUtils.isEmpty(this.getOtProtocolAttributes())
                || !CollectionUtils.isEmpty(this.getComponentsAttributes())
                || !CollectionUtils.isEmpty(this.getRackSlotInfo())
                || !CollectionUtils.isEmpty(this.getRackSlotParent())
                || !CollectionUtils.isEmpty(this.getAppProtocols());
    }
}
