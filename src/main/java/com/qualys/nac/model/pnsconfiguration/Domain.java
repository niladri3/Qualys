package com.qualys.nac.model.pnsconfiguration;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.Builder;
import lombok.Data;
import org.apache.commons.lang3.StringUtils;

/**
 * @author prokade
 */
@Data
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Domain {
    String name;
    Long firstSeen;
    Long lastSeen;
    Long mergeCount;

    public String getName() {
        return StringUtils.isEmpty(name) ? name : name.toLowerCase();
    }
}
