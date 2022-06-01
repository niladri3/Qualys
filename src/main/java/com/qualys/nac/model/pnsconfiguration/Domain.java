package com.qualys.nac.model.pnsconfiguration;

import lombok.Builder;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * @author prokade
 */
@Data
@Builder
public class Domain {
    String name;
    long firstSeen;
    long lastSeen;
    long mergeCount;

    public String getName() {
        return StringUtils.isEmpty(name) ? name : name.toLowerCase();
    }
}
